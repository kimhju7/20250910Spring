package Quiz.chap8;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import chap8.Member;

@Component
public class DeptDao {
private JdbcTemplate jdbcTemplate;
	
	public DeptDao(DataSource dataSource) {
		jdbcTemplate = new JdbcTemplate(dataSource);
	}
	
	
	public List<Dept> selectAll() {  // 전체 조회
		return jdbcTemplate.query("select * from dept",
				(rs, rowNum) -> {      //  람다식 표현
					Dept dept = new Dept(rs.getInt("deptno"), rs.getString("dname"),
							rs.getString("loc"));
					return dept;
				});
	}
	

	
	public void insert(Dept dept) {     // 입력
		jdbcTemplate.update(
				"INSERT INTO dept (deptno, dname, loc) VALUES (?, ?, ?)",
				dept.getDeptno(), dept.getDname(), dept.getLoc()
				);
	}
	
	public void update(Dept dept) {             // 없데이트
//		KeyHolder keyHolder = new GeneratedKeyHolder();
		jdbcTemplate.update(new PreparedStatementCreator() {
			
			@Override
			public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
				PreparedStatement pstmt = con.prepareStatement(
							"update dept set dname = ? , loc = ? where deptno =?"
							);
				pstmt.setString(1, dept.getDname());
				pstmt.setString(2, dept.getLoc());
				pstmt.setInt(3, dept.getDeptno());
				return pstmt;
		
			}

		});
	}
	
	public void delete(Dept dept) {
		jdbcTemplate.update(
				"delete from dept where deptno = ?",
				dept.getDeptno()
				);
	}
	
	
	
	
}
