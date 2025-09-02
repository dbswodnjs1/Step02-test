package com.example.spring09;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.example.spring09.entity.Book;
import com.example.spring09.entity.Client;
import com.example.spring09.entity.Member;
import com.example.spring09.repository.BookRepository;
import com.example.spring09.repository.MemberRepository;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

@SpringBootApplication
public class Spring09JpaApplication {
	/*
	 * spring data JPA 를 dependency 로 추가하고 application.properties 파일에 적절한 jap 설정을 해 놓으면 
	 * EntityManagerFactory 가 bean 으로 관리 된다.
	 */
	
	// 의존객체 주입 받기
	@Autowired
	EntityManagerFactory emf;
	
	@Autowired
	MemberRepository memberRepo;
	
	@Autowired
	BookRepository bookRepo;
	
	@Transactional
	@PostConstruct
	public void helloJPA() {
		//EntityManager 객체를 얻어와서
		EntityManager em = emf.createEntityManager();
		//트레잭션을 시작한다
		EntityTransaction tx = em.getTransaction();
		tx.begin();
		try {
			// Entity 객체를 생성하고 
			Member m1 = Member.builder().name("김구라").addr("노량진").build();
			Member m2 = Member.builder().name("해골").addr("행신동").build();
			Member m3 = Member.builder().name("원숭이").addr("동물원").build();
			
			//Client sample 데이터
			Client c1 = Client.builder().userName("김구라").build();
			Client c2 = Client.builder().userName("해골").build();
			Client c3 = Client.builder().userName("원숭이").build();
			
			// EntityManager 객체의 persist() 메소드를 이용해서 객체에 저장된 정보를 
			// 영속화(영구저장) 할 수 있다.
			em.persist(m1);
			em.persist(m2);
			em.persist(m3);
			
			//Client
			em.persist(c1);
			em.persist(c2);
			em.persist(c3);
			
			
			tx.commit(); // commit 하는 시점에 저장
		} catch (Exception e) {
			e.printStackTrace();
			tx.rollback(); // 예외가 발생한 경우 저장하지 않고 취소 할 수 있다.
	}finally {
		em.close();
		}
		EntityManager em2 = emf.createEntityManager();
		/*
		 *  MEMBER_INFO 라는 테이블의 별칭을 m 이라고 하고 
		 *  m 의 모든 칼럼의 정보를 select 해서 Member,class type 객체에 담겠다는 의미
		 *  row 가 여러개인 경수 getResultList() 메소드를 호출해서 결과를 얻어 낸다.
		 *  Member.class type 을 전달 했기 대문에 List 의 generic 이 Member type 이 된다.
		 */
		
		List<Member> members = em2.createQuery("SELECT m FROM MEMBER_INFO m" , Member.class) //JPQL 문법 적용
								.getResultList();
		for (Member mem : members) {
			System.out.println(mem.getNum() + ":"+mem.getName()+"/"+mem.getAddr());
		}
		em2.close();
		
		// MemberRepsitory 객체를 이용해서 select 작업 하기
		List<Member> list = memberRepo.findAll(); 
		for(Member tmp : list) {
			System.out.println(tmp.getNum()+"|"+tmp.getName()+"|"+tmp.getAddr());
		}

	
		
		
			//EntityManager 객체를 얻어와서
			EntityManager em3 = emf.createEntityManager();
			//트레잭션을 시작한다
			EntityTransaction tx2 = em3.getTransaction();
			tx2.begin();
			try {
				// Entity 객체를 생성하고 
				Book b1 = Book.builder().name("dd").author("dd").build();
				Book b2 = Book.builder().name("ss").author("ss").build();
				Book b3 = Book.builder().name("ff").author("ff").build();
				// EntityManager 객체의 persist() 메소드를 이용해서 객체에 저장된 정보를 
				// 영속화(영구저장) 할 수 있다.
				em3.persist(b1);
				em3.persist(b2);
				em3.persist(b3);
				tx2.commit(); // commit 하는 시점에 저장
			} catch (Exception e) {
				e.printStackTrace();
				tx2.rollback(); // 예외가 발생한 경우 저장하지 않고 취소 할 수 있다.
		}finally {
			em3.close();
			}
			EntityManager em4 = emf.createEntityManager();
			/*
			 *  MEMBER_INFO 라는 테이블의 별칭을 m 이라고 하고 
			 *  m 의 모든 칼럼의 정보를 select 해서 Member,class type 객체에 담겠다는 의미
			 *  row 가 여러개인 경수 getResultList() 메소드를 호출해서 결과를 얻어 낸다.
			 *  Member.class type 을 전달 했기 대문에 List 의 generic 이 Member type 이 된다.
			 */
			
			List<Book> books = em4.createQuery("SELECT b FROM BOOK_INFO b" , Book.class)
									.getResultList();
			for (Book bo : books) {
				System.out.println(bo.getId() + ":"+bo.getName()+"/"+bo.getAuthor());
			}
			em4.close();
			
			// MemberRepsitory 객체를 이용해서 select 작업 하기
			List<Book> list2 = bookRepo.findAll(); 
			for(Book tmp : list2) {
				System.out.println(tmp.getId()+"|"+tmp.getName()+"|"+tmp.getAuthor());
			}
		
					
	}

	public static void main(String[] args) {
		SpringApplication.run(Spring09JpaApplication.class, args);
	}

}
