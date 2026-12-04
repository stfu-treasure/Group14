import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    OrderRepo repo;

    public List<Order> viewOrders(){

        return repo.findAll();
    }
}
