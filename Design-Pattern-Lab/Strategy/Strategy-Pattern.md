# Ví dụ Strategy Pattern: Thanh toán

## Mục đích
Chiến lược (Strategy Pattern) cho phép tách phần thay đổi của thuật toán ra khỏi phần cố định. Trong ví dụ này, ta dùng Strategy để xử lý nhiều phương thức thanh toán khác nhau mà không phải sửa đổi code hiện có.

## Thành phần chính

- `PaymentStrategy`: interface chung cho các chiến lược thanh toán.
- `PaypalStrategy`: cài đặt cụ thể cho thanh toán bằng Paypal.
- `VNPayStrategy`: cài đặt cụ thể cho thanh toán bằng VNPay.
- `PaymentContext`: lớp `Context` nhận một `PaymentStrategy` và thực thi phương thức `pay()`.
- `Main`: điểm bắt đầu ứng dụng, tạo `PaymentContext` với các strategy khác nhau.

## Cấu trúc lớp

1. `PaymentStrategy` định nghĩa phương thức `pay()`.
2. `PaypalStrategy` và `VNPayStrategy` triển khai `PaymentStrategy`.
3. `PaymentContext` nhận một đối tượng `PaymentStrategy` trong constructor và gọi `strategy.pay()` trong `execute()`.
4. `Main` tạo các `PaymentContext` với từng chiến lược cụ thể, sau đó chạy `execute()`.

## Dòng chảy thực thi

1. `Main` khởi tạo `PaymentContext` với `new PaypalStrategy()`.
2. `PaymentContext.execute()` gọi `strategy.pay()`, in ra `Paypal`.
3. `Main` khởi tạo `PaymentContext` với `new VNPayStrategy()`.
4. `PaymentContext.execute()` gọi `strategy.pay()`, in ra `VNPay`.

## Lợi ích

- Dễ mở rộng: muốn thêm phương thức thanh toán mới chỉ cần thêm class mới implements `PaymentStrategy`.
- Không sửa code `PaymentContext` hay `Main` khi thêm chiến lược mới.
- Tách rời logic thanh toán cụ thể khỏi logic điều phối.

## Ví dụ cụ thể

- `PaymentStrategy.java`
  - interface: `void pay();`
- `PaypalStrategy.java`
  - in ra: `Paypal`
- `VNPayStrategy.java`
  - in ra: `VNPay`
- `PaymentContext.java`
  - giữ và gọi strategy
- `Main.java`
  - chạy hai chiến lược khác nhau

Khi chạy `Main`, kết quả console sẽ là:

```
Paypal
VNPay
```

## Mở rộng
Nếu cần thêm `CreditCardStrategy` hoặc `ZaloPayStrategy`, chỉ cần:

- tạo class mới implement `PaymentStrategy`
- truyền instance vào `PaymentContext`

Không cần thay đổi các class hiện tại khác.
