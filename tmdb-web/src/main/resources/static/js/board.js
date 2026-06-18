$().ready(function () {
    
    $("#movieVO").on("submit", function (event) {
       // 이미 브라우저에 할당된 submit callback 이벤트를 제거한다
       event.preventDefault();

       // form 내부에 존재하는 ".validation-error" 엘리먼트를 모두 제거
       $(this).find(".validation-error").remove();

       var title = $("#title").val();
       if (!subject) {
         var titleErrorMessage = $("<div>");
         titleErrorMessage.addClass("validation-error");
         titleErrorMessage.text("제목을 입력하세요");

         $("#title").after(titleErrorMessage);
       }
       // 제대로 입력하지 않았다
       // ==> 에러 메세지를 화면에 보여준다, 폼 전송x
       var language = $("#language").val();
       if (!email) {
         var emailErrorMessage = $("<div>");
         languageErrorMessage.addClass("validation-error");
         languageErrorMessage.text("어떤 언어");

         $("#language").after(languageErrorMessage);
       }


      
       var state = $("#state").val();
       if (!content) {
         var stateMessageErrorMessage = $("<div>");
         stateMessageErrorMessage.addClass("validation-error");
         stateMessageErrorMessage.text("상태를 입력하세요");

         $("#state").after(contentErrorMessage);
       }

       // 제대로 입력했다 ==> 폼을 전송
       if ($(".validation-error").length == 0) {
        
         this.submit(); 
       }
     });
    
    

    var fileInput = $("<input />");
    fileInput.attr({
      type: "file",
      name: "attachFile",
    });

    
  });

