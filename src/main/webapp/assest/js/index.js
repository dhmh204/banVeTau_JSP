var endDate = document.getElementById("end-date");
var modalInstruction = document.getElementById("modal-instruction");
var modalNotify = document.getElementById("modal-notify");
var listTicket = document.querySelector("p.list-tickets");
var buyTicket = document.querySelector(".buy-ticket")

buyTicket.onclick = function(){
    if(listTicket.innerHTML == "Chưa có vé"){
        modalNotify.classList.add("show")
    }
}


function buyTicket(){
    alert(123);
}

function viewIntrustion(){
    modalInstruction.classList.add("show");

  
}

function cancelInstruction(){
    modalInstruction.classList.remove("show");
}


function disable(){
    endDate.disabled  = true;
}

function able(){
    endDate.disabled  = false;

}

// function viewIntrustion(){
//     modalNotify.classList.add("show");
// }

function cancelNotify(){
    modalNotify.classList.remove("show");
}

