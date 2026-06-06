$(document).ready(function () {
    $("#fileUploadForm").on("submit", function (event) {
        // Prevent the default browser form submission redirect
        event.preventDefault();

        // Target the native HTML Form element inside jQuery
        var form = $('#fileUploadForm')[0];
        
        // Wrap the form data into a FormData object
        var data = new FormData(form);

        // Disable submit button during upload activity
        $("#btnSubmit").prop("disabled", true);
        $("#uploadStatus").text("Uploading file, please wait...");

        $.ajax({
            type: "POST",
            enctype: 'multipart/form-data',
            url: "/upload",
            data: data,
            processData: false, // Prevents jQuery from converting the data into a query string
            contentType: false, // Tells jQuery not to set any boundary-less Content-Type header
            cache: false,
            success: function (response) {
                $("#uploadStatus").text(response);
                $("#uploadStatus").css("color", "green");
                $("#btnSubmit").prop("disabled", false);
                $('#fileUploadForm')[0].reset(); // Clear form fields
            },
            error: function (xhr) {
                $("#uploadStatus").text("Error: " + xhr.responseText);
                $("#uploadStatus").css("color", "red");
                $("#btnSubmit").prop("disabled", false);
            }
        });
    });
});