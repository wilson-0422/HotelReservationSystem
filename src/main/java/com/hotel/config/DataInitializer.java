package com.hotel.config;

import com.hotel.model.*;
import com.hotel.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
            UserRepository userRepository,
            RoomRepository roomRepository,
            CustomerRepository customerRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() > 0) {
                return;
            }

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");
            admin.setEnabled(true);
            userRepository.save(admin);

            User user1 = new User();
            user1.setUsername("zhangsan");
            user1.setPassword(passwordEncoder.encode("password123"));
            user1.setRole("ROLE_USER");
            user1.setEnabled(true);
            userRepository.save(user1);

            User user2 = new User();
            user2.setUsername("lisi");
            user2.setPassword(passwordEncoder.encode("password123"));
            user2.setRole("ROLE_USER");
            user2.setEnabled(true);
            userRepository.save(user2);

            Room room1 = new Room();
            room1.setRoomNumber("101");
            room1.setRoomType("单人间");
            room1.setPrice(new BigDecimal("299.00"));
            room1.setCapacity(1);
            room1.setFloor(1);
            room1.setDescription("舒适单人间，配有大床、独立卫浴、免费WiFi");
            room1.setImageUrl("/images/room-single.jpg");
            room1.setAvailable(true);
            roomRepository.save(room1);

            Room room2 = new Room();
            room2.setRoomNumber("102");
            room2.setRoomType("单人间");
            room2.setPrice(new BigDecimal("299.00"));
            room2.setCapacity(1);
            room2.setFloor(1);
            room2.setDescription("温馨单人间，阳光充足，配有大床、空调、电视");
            room2.setImageUrl("/images/room-single.jpg");
            room2.setAvailable(true);
            roomRepository.save(room2);

            Room room3 = new Room();
            room3.setRoomNumber("201");
            room3.setRoomType("双人间");
            room3.setPrice(new BigDecimal("499.00"));
            room3.setCapacity(2);
            room3.setFloor(2);
            room3.setDescription("豪华双人间，配有双人床、落地窗、浴缸、迷你吧");
            room3.setImageUrl("/images/room-double.jpg");
            room3.setAvailable(true);
            roomRepository.save(room3);

            Room room4 = new Room();
            room4.setRoomNumber("202");
            room4.setRoomType("双人间");
            room4.setPrice(new BigDecimal("499.00"));
            room4.setCapacity(2);
            room4.setFloor(2);
            room4.setDescription("商务双人间，配有两张单人床、办公桌、高速网络");
            room4.setImageUrl("/images/room-double.jpg");
            room4.setAvailable(true);
            roomRepository.save(room4);

            Room room5 = new Room();
            room5.setRoomNumber("301");
            room5.setRoomType("套房");
            room5.setPrice(new BigDecimal("899.00"));
            room5.setCapacity(4);
            room5.setFloor(3);
            room5.setDescription("总统套房，配有客厅、卧室、按摩浴缸、全景落地窗");
            room5.setImageUrl("/images/room-suite.jpg");
            room5.setAvailable(true);
            roomRepository.save(room5);

            Room room6 = new Room();
            room6.setRoomNumber("302");
            room6.setRoomType("套房");
            room6.setPrice(new BigDecimal("799.00"));
            room6.setCapacity(3);
            room6.setFloor(3);
            room6.setDescription("家庭套房，配有主卧、儿童房、小厨房");
            room6.setImageUrl("/images/room-suite.jpg");
            room6.setAvailable(true);
            roomRepository.save(room6);

            Room room7 = new Room();
            room7.setRoomNumber("401");
            room7.setRoomType("豪华套房");
            room7.setPrice(new BigDecimal("1299.00"));
            room7.setCapacity(4);
            room7.setFloor(4);
            room7.setDescription("顶级豪华套房，配有两间卧室、私人健身房、天际线景观");
            room7.setImageUrl("/images/room-deluxe.jpg");
            room7.setAvailable(true);
            roomRepository.save(room7);

            Room room8 = new Room();
            room8.setRoomNumber("402");
            room8.setRoomType("豪华套房");
            room8.setPrice(new BigDecimal("1399.00"));
            room8.setCapacity(4);
            room8.setFloor(4);
            room8.setDescription("皇家套房，配有管家服务、私人泳池、全景阳台");
            room8.setImageUrl("/images/room-deluxe.jpg");
            room8.setAvailable(true);
            roomRepository.save(room8);

            Customer customer1 = new Customer();
            customer1.setFirstName("张");
            customer1.setLastName("三");
            customer1.setEmail("zhangsan@example.com");
            customer1.setPhone("13800138001");
            customer1.setIdNumber("110101199001011234");
            customer1.setGender("男");
            customer1.setAddress("北京市朝阳区建国路100号");
            customer1.setUser(user1);
            customerRepository.save(customer1);

            Customer customer2 = new Customer();
            customer2.setFirstName("李");
            customer2.setLastName("四");
            customer2.setEmail("lisi@example.com");
            customer2.setPhone("13800138002");
            customer2.setIdNumber("310101199205051234");
            customer2.setGender("女");
            customer2.setAddress("上海市浦东新区陆家嘴200号");
            customer2.setUser(user2);
            customerRepository.save(customer2);

            System.out.println("========================================");
            System.out.println("  酒店预订系统数据初始化完成！");
            System.out.println("  默认管理员账户: admin / admin123");
            System.out.println("  默认用户账户: zhangsan / password123");
            System.out.println("  默认用户账户: lisi / password123");
            System.out.println("========================================");
        };
    }
}