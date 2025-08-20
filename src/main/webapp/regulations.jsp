<%@page import="java.text.SimpleDateFormat"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <link rel="stylesheet" href="./assest/css/common.css" />
    <title>Tổng công ty đường sắt Việt Nam</title>
    <script src="./assest/js/index.js"></script>
    <link rel="stylesheet" href="./assest/css/regulation.css" />
    <link rel="icon" type="image/x-icon" href="./assest/img/logoTitle.jpg" />

    <script
      src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"
      integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz"
      crossorigin="anonymous"
    ></script>
    <link
      rel="stylesheet"
      href="./assest/font/fontawesome-free-6.5.2-web/css/all.min.css"
    />
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH"
      crossorigin="anonymous"
    />
  </head>
  <div>
  <%

	java.util.Date currentDate = new java.util.Date();
	SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
	String formattedDate = dateFormat.format(currentDate);
	
	String[] arr = formattedDate.split("/");
	String year =arr[2];
	String month = arr[1]; 
	String day = arr[0]; 
	int dayOfWeek = currentDate.getDay(); 
	String[] weekdays = new String[] { "Chủ Nhật", "Thứ Hai", "Thứ Ba", "Thứ Tư", "Thứ Năm", "Thứ Sáu", "Thứ Bảy" };
	String dayOfWeekName = weekdays[dayOfWeek];

	String date = dayOfWeekName + ", ngày " + day + ", tháng " + month + ", năm " +year; 
	String dateMin = year + "-" + month + "-" + day; 
  %>
    <script src="./assest/js/index.js"></script>
     <!-- start header  -->
    <div id="header">
      <div class="center">
        <div class="header-img-logo">
          <img
            src=".//assest/img/LOGO_n.png"
            alt="Logo công ty đường sắt Việt Nam"
          />
        </div>
        <div class="header-date"><%=date %></div>
        <div class="clear"></div>
      </div>
    </div>
    <!-- end header-->
    <!-- start nav -->
    <nav id="navbar">
      <ul class="center">
        <li>
          <a href="./index.jsp"><i class="fa-solid fa-house home-icon"></i></a>
        </li>
        <li>|</li>
        <li><a href="./index.jsp">Tìm vé</a></li>
        <li>|</li>
        <li><a href="./searchTicket.jsp">Thông tin đặt chỗ</a></li>
        <li>|</li>
        <li><a href="./Canceled.jsp">Trả vé</a></li>
        <li>|</li>
        <li>
          <a href="https://k.vnticketonline.vn/#/thongtinhanhtrinh/gadi"
            >Giờ tàu - giờ vé</a
          >
        </li>
        <li>|</li>
        <li><a href="./regulations.jsp">Các quy định</a></li>
        <li>|</li>
        <li><a href="./instruction.jsp">Hướng dẫn</a></li>
        <li>|</li>
        <li><a href="./contact.jsp">Liên hệ</a></li>
      </ul>
    </nav>
    <!-- end nav -->
    <div id="content">
      <div class="container flex">
        <div class="img-left">
          <img src="./assest/img/dsvn1.jpg" alt="Ảnh khuyến cáo" />
        </div>
        <div class="center">
              <!-- Chèn code java -->
              <div class="lable">
                <b>Các quy định</b>
              </div>
              <div class="list-group">
                <div class="list-group-item" >
                  <span class="badge left">1</span>
                  <a href="#">Các Điều kiện & Điều khoản</a>
                </div>
                <div class="list-group-item child">
                  <a href="">1.1. Quy định vận chuyển</a>
                </div>
                <div class="list-group-item child">
                  <a href="">1.2. Điều kiện sử dụng hệ thống mua vé trực tuyến</a>
                </div>
                <div class="list-group-item child">
                  <a href="">1.3. Điều khoản sử dụng website.vn</a>
                </div>
                <div class="list-group-item">
                  <span class="badge left">2</span>
                  <a href="">Phương thức thanh toán</a>
                </div>
                <div class="list-group-item">
                  <span class="badge left">3</span>
                  <a href="">Chính sách hoàn trả vé</a>
                </div>
                <div class="list-group-item">
                  <span class="badge left">4</span>
                  <a href="">Chính sách Bảo Mật Thông Tin</a>
                </div>
          </div>
    
          <div class="note">
            <div class="center flex">
              <p>
                Chú ý:<br />
                - Chính sách giá vé và quy định đổi trả của Công ty CPVTĐS Sài Gòn
                vui lòng bấm
                <b
                  ><a
                    href="https://saigonrailway.com.vn/quy-dinh-doi-tra-ve-626-25.html"
                    >vào đây</a
                  ></b
                ><br />
                - Chính sách giá vé và quy định đổi trả của Công ty CPVTĐS Hà Nội
                vui lòng bấm
                <b
                  ><a
                    href="https://www.vantaiduongsathanoi.vn/2023/10/17/chinh-sach-gia-ve-tau-thong-nhat-uu-dai-trong-dip-tet-nguyen-dan-giap-thin-2024/"
                    >vào đây</a
                  ></b
                ><br />
              </p>
            </div>
          </div>
          <div class="download">
            <div class="center text-center">
              <div class="download-text">Tải ứng dụng</div>
              <div class="download-link">
                <a
                  href="https://apps.apple.com/us/app/v%C3%A9-t%C3%A0u/id1515139705"
                  ><img src="./assest/img/appstore.png" alt="App Store"
                /></a>
                <a
                  href="https://play.google.com/store/apps/details?id=com.tls.dsvn.muave2&pli=1"
                  ><img src="./assest/img/playstore.png" alt=""
                /></a>
              </div>
            </div>
          </div>
        </div>
         <div class="img-right">
          <img src="./assest/img/dsvn2.jpg" alt="Ảnh khuyến cáo" />
        </div>
        </div>
    </div>
    <div id="footer">
      <div class="center">
        <div class="bar"></div>
        <div class="footer-text">
          <p class="text-center text-color-black">
            Tổng công ty Đường sắt Việt Nam. Số 118 đường Lê Duẩn, Phường Cửa
            Nam, Quận Hoàn Kiếm, Thành phố Hà Nội, Việt Nam.
          </p>
          <p class="text-center">
            Giấy chứng nhận ĐKKD số 113642 theo QĐ thành lập số 973/QĐ-TTg ngày
            25/06/2010 của Thủ tướng Chính phủ.
          </p>
          <p class="text-center">
            Mã số doanh nghiệp: 0100105052, đăng ký lần đầu ngày 26/07/2010,
            đăng ký thay đổi lần 4 ngày 27/06/2014 tại Sở KHĐT Thành phố Hà Nội
          </p>
        </div>
        <div class="footer-img flex">
          <a href="http://online.gov.vn/Home/WebDetails/69864"><img src="./assest/img/logoSaleNoti.png" alt="" /></a>
        </div>
      </div>
    </div>
    <div id="modal-instruction" class="flex"  >
      <div class="modal-container">
        <h4>Hướng dẫn tra cứu hóa đơn điện tử</h4>
        <hr />
        <p class="modal-content">
          - Bắt đầu từ 0 giờ ngày 1/6/2016, đối với các vé bán tại các điểm bán
          vé thuộc Công ty VTĐS Hà Nội, Hipt sẽ xuất hóa đơn điện tử bán vé.
          Khách hàng tra cứu thông tin hóa đơn tại địa chỉ web site:
          <b><a class="color-blue" href="">http://hoadon.vtdshn.vn</a></b
          ><br />

          - Để tra cứu hóa đơn cho các vé bán của Công ty VTĐS Hà Nội từ
          31/5/2016 trở về trước, khách hàng vào web site:
          <b><a class="color-blue">http://hoadon.vantaiduongsathanoi.vn</a></b
          ><br />

          - Đối với các vé bán tại các điểm bán vé thuộc Công ty VTĐS Sài Gòn,
          VNPT vẫn xuất hóa đơn điện tử bán vé như trước đây. Khách hàng tra cứu
          thông tin hóa đơn tại địa chỉ web site:
          <b><a class="color-blue">http://hoadon.duongsatsaigon.vn</a></b
          ><br />

          - Đối với các vé mua tại các điểm bán vé thuộc Công ty VTĐS Sài Gòn và
          trả vé tại các điểm bán vé thuộc Công ty VTĐS Hà Nội, khách hàng tra
          cứu hóa đơn gốc và hóa đơn điều chỉnh tại web site:
          <b><a class="color-blue">http://hoadon.duongsatsaigon.vn</a></b
          ><br />
          - Đối với các vé mua tại các điểm bán vé thuộc Công ty VTĐS Hà Nội và
          trả vé tại các điểm bán vé thuộc Công ty VTĐS Sài Gòn, khách hàng tra
          cứu hóa đơn gốc và hóa đơn điều chỉnh tại web site:
          <b><a class="color-blue">http://hoadon.vtdshn.vn</a></b
          ><br />
        </p>
        <hr />
        <div class="button">
          <button class="btn btn-primary" onclick="cancelInstruction()">
            <i class="fa-regular fa-circle-xmark"></i>Đóng lại
          </button>
        </div>
      </div>
    </div>
    <div id="modal-notify" class="flex">
      <div class="modal-container">
        <h4>Thông báo</h4>
        <hr>
        <div class="modal-content">Chưa có vé nào trong giỏ vé.</div>
        <hr>
        <div class="button">
          <button class="btn btn-primary" onclick="cancelNotify()">
            <i class="fa-regular fa-circle-xmark"></i>Đóng lại
          </button>
      </div>
    </div></div>
    <script src="./assest/js/index.js"></script>
    <script src="./assest/js/buyTicket.js"></script>
  </body>
</html>
