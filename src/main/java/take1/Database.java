package take1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;


class Database implements AutoCloseable{
	
	static final String url = System.getenv().getOrDefault("DB_URL","jdbc:mariadb://localhost:3306/omninote");

	static final String userName = System.getenv().getOrDefault("DB_USER","username");

	static final String passWord = System.getenv().getOrDefault("DB_PASSWORD","password");
	Connection conn;
	
	@Override
	public void close() throws  SQLException {

		this.conn.close();
	}
	
	Database() throws SQLException{
		this.conn = DriverManager.getConnection(url,userName,passWord);
	}








	
	int check(String uName , String pWord) throws SQLException{
		PreparedStatement stmt = conn.prepareStatement("select * from credentials where username =?");
		stmt.setString(1,uName);

		ResultSet rows  = stmt.executeQuery();
		if((!rows.next())){
			return -1;
		}

		String origPass = rows.getString("password");
		if(origPass.equals(pWord)){
			int origId = rows.getInt("id");
			return origId;
		}else{
			return -1;

		}	}



	int add(String uName, String pWord) throws SQLException{
		PreparedStatement stmt = conn.prepareStatement("select * from credentials where username= ?");
		stmt.setString(1,uName);
		ResultSet rows = stmt.executeQuery();
		if(rows.next()){
			return -1;	
		}
		stmt = conn.prepareStatement("insert into credentials(username, password) value(?,?)");
		stmt.setString(1,uName);
		stmt.setString(2,pWord);
		stmt.executeUpdate();

		stmt = conn.prepareStatement("select * from credentials where username =?");
		stmt.setString(1,uName);
		rows = stmt.executeQuery();
		rows.next();
		int id = rows.getInt("id");
		return id;
	}



	int addNote(Note sample){

		int data =0;
		try{
		PreparedStatement stmt= conn.prepareStatement("insert into notes(user_id,title,body) value(?,?,?)");

		stmt.setInt(1,sample.getuid());
		stmt.setString(2, sample.getTitle());
		stmt.setString(3,sample.getBody());


		
		data =	stmt.executeUpdate();
		}catch(Exception e){
			System.out.println("Unable to insert note");
		}
		return data;
		
	}

		







}
