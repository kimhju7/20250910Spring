package Quiz.chap8;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppCtx.class);
		DeptDao de = ctx.getBean(DeptDao.class);
		
//		Dept dept = new Dept(56, "마케팅팀", "경기도");     // 입력
//		de.insert(dept);
//		System.out.println("입력!");
		
//		System.out.println(de.selectAll());        // 전체 조회
		
//		Dept dept =  new Dept(56, "출장팀", "강남");     // 수정
//		de.update(dept);
//		System.out.println("수정!");
		
		Dept dept = new Dept(56, null, null);       // 삭제
		de.delete(dept);
		System.out.println("삭제!");
		
	}

}
