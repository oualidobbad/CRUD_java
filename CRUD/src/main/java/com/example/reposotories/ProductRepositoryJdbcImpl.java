package main.java.com.example.reposotories;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;
import main.java.com.example.models.Products;
import javax.sql.DataSource;

public class ProductRepositoryJdbcImpl implements ProductRepository {
private final DataSource dataSource;

	public ProductRepositoryJdbcImpl(DataSource dataSource) {
		this.dataSource = dataSource;
	}	

	@Override
	public Optional<Products> findById(long id) {
		String sql = "SELECT * FROM products WHERE id = ?";
		try(Connection con = dataSource.getConnection();
			PreparedStatement ps = con.prepareStatement(sql)) 
		{
			ps.setLong(1, id);
			try(ResultSet rs = ps.executeQuery();){
				if (rs.next()) {
					Products pr = new Products();
					pr.setId(rs.getLong("id"));
					pr.setName(rs.getString("name"));
					pr.setPrice(rs.getDouble("price"));
					pr.setStock(rs.getInt("stock"));
					return Optional.of(pr);
				}
			}
		} 
		catch (Exception e) {
			System.err.println("Error fetching product with id " + id + ": " + e.getMessage());
		}
		return Optional.empty();
	}

	@Override
	public void save(Products product) {
		if (product == null)
			return ;
		String sql = "INSERT INTO products (name, price, stock) VALUES (?, ?, ?)";
		try(Connection con = dataSource.getConnection();
			PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, product.getName());
			ps.setDouble(2, product.getPrice());
			ps.setInt(3, product.getStock());
			ps.executeUpdate();
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()){
					product.setId(rs.getLong("id"));
				}	
			}
		} catch (Exception e) {
			System.err.println("Error saving product: " + e.getMessage());
		}
	}

}