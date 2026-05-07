package com.busticket;

import com.busticket.entity.Location;
import com.busticket.entity.Route;
import com.busticket.entity.User;
import com.busticket.repository.LocationRepository;
import com.busticket.repository.RouteRepository;
import com.busticket.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class Project2It210Application {

    public static void main(String[] args) {
        SpringApplication.run(Project2It210Application.class, args);
    }
    @Bean
    public CommandLineRunner initData(UserRepository userRepository,
                                      LocationRepository locationRepository,
                                      RouteRepository routeRepository) {
        return args -> {
            // 1. Khởi tạo Admin
            if (userRepository.findByUsername("admin") == null) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPasswordHash(new BCryptPasswordEncoder().encode("123456"));
                admin.setRole("ADMIN");
                admin.setFullName("Quản Trị Viên");
                userRepository.save(admin);
            }

            // 2. Khởi tạo Tỉnh thành (Nếu chưa có dữ liệu)
            if (locationRepository.count() == 0) {
                Location hanoi = new Location(); hanoi.setName("Hà Nội");
                Location haiphong = new Location(); haiphong.setName("Hải Phòng");
                Location namdinh = new Location(); namdinh.setName("Nam Định");

                locationRepository.save(hanoi);
                locationRepository.save(haiphong);
                locationRepository.save(namdinh);

                // 3. Khởi tạo Tuyến đường (Sau khi đã có tỉnh thành)
                Route r1 = new Route();
                r1.setDeparture(hanoi);
                r1.setArrival(haiphong);
                r1.setDistance(120.0);
                routeRepository.save(r1);

                Route r2 = new Route();
                r2.setDeparture(hanoi);
                r2.setArrival(namdinh);
                r2.setDistance(95.5);
                routeRepository.save(r2);
            }

            System.out.println(">> Đã kiểm tra và nạp dữ liệu nền tảng thành công!");
        };
    }
}
