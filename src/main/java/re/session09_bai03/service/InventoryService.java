package re.session09_bai03.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class InventoryService {

    public String updateStock(String productId, int qty) {
        log.info("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);

        if (qty < 0) {
            log.warn("Số lượng âm không hợp lệ cho SP: {}", productId);
            return "Cập nhật thất bại: số lượng âm!";
        }

        try {
            // giả lập logic cập nhật kho
            if ("DBFAIL".equals(productId)) {
                throw new RuntimeException("Lỗi kết nối DB");
            }
            log.info("Cập nhật thành công cho SP: {}, SL: {}", productId, qty);
            return "Cập nhật thành công!";
        } catch (Exception e) {
            log.error("Lỗi hệ thống khi cập nhật SP: {}", productId, e);
            return "Lỗi hệ thống!";
        }
    }
}
