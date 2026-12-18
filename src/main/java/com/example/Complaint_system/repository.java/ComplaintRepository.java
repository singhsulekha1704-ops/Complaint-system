package 
    com.example.Complaint_system.repository;

    import
    com.example.Complaint_system.entity.Complaint;
    import 
    org.springframework.data.jpa.repository.JpaRepository;
    public interface 
    ComplaintRepository extends JpaRepository<Complaint, Long> {
    }

