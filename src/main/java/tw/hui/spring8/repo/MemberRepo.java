package tw.hui.spring8.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tw.hui.spring8.entity.Member;

public interface MemberRepo extends JpaRepository<Member, Integer> {
	Optional<Member> findByEmail(String email);
}
