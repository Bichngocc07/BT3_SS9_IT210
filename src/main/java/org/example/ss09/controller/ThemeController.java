package org.example.ss09.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class ThemeController {

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {

        if (!theme.equals("dark") && !theme.equals("light")) {
            theme = "light";
        }

        Cookie cookie = new Cookie("theme", theme);

        cookie.setMaxAge(30 * 24 * 60 * 60);

        cookie.setHttpOnly(true);

        response.addCookie(cookie);

        return "redirect:/";
    }
}
//Phần 1 – Phân tích (I/O) & Thiết kế giải pháp
//🔹 1. Xác định công cụ sử dụng
//Chọn: Cookie
//✔Lý do:
//Cookie được lưu trực tiếp trên trình duyệt (client)
//Có thể thiết lập thời gian sống (maxAge) → đáp ứng yêu cầu ít nhất 30 ngày
//Sau khi:
//Tắt trình duyệt
//Tắt máy
//→ Cookie vẫn tồn tại và được gửi lại server ở các lần truy cập sau
//
//Vì vậy, Cookie phù hợp để lưu thiết lập giao diện (light/dark mode) lâu dài
//
//Không sử dụng Session vì:
//Session được lưu trên server
//Session sẽ:
//Bị mất khi người dùng đóng trình duyệt
//Hoặc hết thời gian timeout
//
//→ Không đáp ứng yêu cầu:
//
//        “Hôm sau mở lại vẫn phải là Dark Mode”

//. Phân tích I/O (Input / Output)
//Input:
//Người dùng chọn:
//light hoặc dark
//Output:
//Cookie được lưu trên trình duyệt
//Ở lần truy cập sau:
//Trình duyệt gửi Cookie lên server
//Server đọc và hiển thị đúng giao diện
//1. Validate dữ liệu đầu vào
//Không tin dữ liệu từ client
//Chỉ chấp nhận 2 giá trị hợp lệ:
//light hoặc dark
//if (!theme.equals("light") && !theme.equals("dark")) {
//theme = "light";
//        }
//
//Ngăn chặn việc inject script
//
//2. Sử dụng HttpOnly Cookie
//cookie.setHttpOnly(true);
//
// Ý nghĩa:
//
//JavaScript không thể truy cập cookie
//Hacker không thể dùng document.cookie để đánh cắp
//3. (Khuyến khích) Secure Cookie
//cookie.setSecure(true);
//
//Cookie chỉ gửi qua HTTPS → tăng bảo mật
//
//4. Không render trực tiếp dữ liệu nguy hiểm ra HTML
//Không hiển thị dữ liệu chưa kiểm tra
//Tránh XSS ở tầng View