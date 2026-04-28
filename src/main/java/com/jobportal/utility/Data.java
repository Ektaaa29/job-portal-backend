package com.jobportal.utility;

public class Data {
    public static String getMessageBody(String otp , String name) {
        return """
            <!DOCTYPE html>
            <html>
            <body style="font-family: Arial, sans-serif; background-color:#f4f4f4; padding:20px;">

                <div style="max-width:600px;
                            background:white;
                            margin:auto;
                            padding:20px;
                            border-radius:10px;
                            text-align:center;
                            box-shadow:0px 0px 10px rgba(0,0,0,0.1);">

                    <h2 style="color:#007bff;">Job Portal - Email Verification</h2>

                    <p>Hello User,</p>

                    <p>Your OTP for email verification is:</p>

                    <div style="font-size:28px;
                                font-weight:bold;
                                color:white;
                                background:#007bff;
                                padding:15px;
                                display:inline-block;
                                border-radius:8px;
                                letter-spacing:5px;
                                margin:20px 0;">
                        """ + otp + """
                    </div>

                    <p>This OTP is valid for <b>5 minutes</b>.</p>

                    <p>Please do not share this OTP with anyone.</p>

                    <hr>

                    <p style="font-size:12px; color:gray;">
                        If you didn’t request this OTP, please ignore this email.
                    </p>

                    <p style="font-size:12px; color:gray;">
                        © 2026 Job Portal. All rights reserved.
                    </p>

                </div>

            </body>
            </html>
            """;
    }
}