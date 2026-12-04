import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController {
    @Autowired
    OrderService service;

    @GetMapping("/Order")
    public List<Order> viewOrders(){
        return service.viewOrders();

    }
}
