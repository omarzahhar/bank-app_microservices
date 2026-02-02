package ma.formation.msa.repository;


import ma.formation.msa.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AccountRepository extends JpaRepository<BankAccount,String> {
}