<%@page import="java.text.SimpleDateFormat"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
  <head>
   <%
 	 String path = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
	+ request.getContextPath();%>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Tổng công ty đường sắt Việt Nam</title>
    <script src="./assest/js/index.js"></script>
    <link rel="icon" type="image/x-icon" href="<%=path%>/assest/img/logoTitle.jpg" />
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
     <!-- start header  -->
    <div id="header">
      <div class="center">
        <div class="header-img-logo">
          <img
            src="<%=path %>/assest/img/LOGO_n.png"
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
          <img src="<%=path%>/assest/img/dsvn1.jpg" alt="Ảnh khuyến cáo" />
        </div>
        <div class="center">
             <h3 class="text-center color-blue mt-4">XIN LỖI, TRANG BẠN TÌM HIỆN KHÔNG CÓ, XIN VUI LÒNG QUAY VỀ TRANG CHỦ!</h3>
        	<hr>    
             <div class="text-center" ><a type="button" href="index.jsp" class="btn btn-primary mt-2">Quay về trang chủ</a></div>
        </div>
        <!-- end center -->
         <div class="img-right">
          <img src="<%=path%>/assest/img/dsvn2.jpg" alt="Ảnh khuyến cáo" />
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
          <a href="http://online.gov.vn/Home/WebDetails/69864"><img src="<%=path%>/assest/img/logoSaleNoti.png" alt="" /></a>
        </div>
      </div>
    </div>
  </body>
<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	font-family: "Helvetica Neue", Helvetica, Arial, sans-serif;
	font-size: 15px;
	color: #0091d4;
}

.red, .error, .required {
	color: red !important ;
}

.error {
	font-size: 12px !important;
}

.weight-600 {
	font-weight: 600;
}

.required {
	margin-left: 5px;
}

.flex {
	display: flex;
	gap: 10px;
}

.left {
	float: left;
}

.right {
	float: right;
}

hr {
	color: #7c7c7c;
}

.center {
	margin: 0 auto;
	max-width: 1024px;
}

.clear {
	clear: both;
}

.color-blue {
	color: #0091d4;
}

b a {
	text-decoration: none;
}

b a:hover {
	text-decoration: underline;
}

.button .btn {
	font-size: 12px;
	background-image: linear-gradient(#54b4eb, #2fa4e7 60%, #1d9ce5);
	background-repeat: no-repeat;
	border-bottom: 1px solid #178acc;
}

#header {
	background: linear-gradient(#0083c1, #0091d4);
	position: sticky;
	top: 0;
	z-index: 2;
}

#header .header-img-logo {
	float: left;
	width: 236px;
}

#header .header-img-logo img {
	width: 236px;
}

#header .header-date {
	display: block;
	float: left;
	margin-top: 62px;
	color: white;
}

#navbar {
	background-color: #1995dc;
	margin: 15px 0 15px 0;
}

#navbar li {
	display: inline;
	color: white;
}

#navbar li a {
	text-decoration: none;
	margin: 15px;
	color: white;
}

#navbar .home-icon {
	width: 15px;
	color: white;
}
#footer .center {
	padding: 0px;
}

#footer .bar {
	background-color: #ccc;
	height: 50px;
	margin-bottom: 20px;
}

#footer .footer-text p {
	font-size: 16px;
	font-family: "Time new romand";
	margin-bottom: 0;
	color: rgb(175, 63, 63);
	margin-bottom: 5px;
}

#footer .footer-text .text-color-black {
	color: black;
}

#footer .footer-img {
	justify-content: center;
	margin: 20px 0;
}

#footer .footer-img img {
	width: 150px;
}
</style>
</html>
