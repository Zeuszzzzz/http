package httpServer.Enums;

public enum Status{
//1XX
	Continue_100(100, "Continue"),
        SwitchingProtocols_101(101, "Switching Protocols"),

        /** @deprecated Not for use in new websites. */
        @Deprecated
        Processing_102(102, "Processing"),

        EarlyHints_103(103, "Early Hints"),

//2XX
	Ok_200(200, "OK"),
        Created_201(201, "Created"),
        Accepted_202(202, "Accepted"),
        NonAuthoritativeInformation_203(203, "Non-Authoritative Information"),
        NoContent_204(204, "No Content"),
        ResetContent_205(205, "Reset Content"),
        PartialContent_206(206, "Partial Content"),
        MultiStatus_207(207, "Multi-Status"),
        AlreadyReported_208(208, "Already Reported"),
        IMUsed_226(226, "IM Used"),

//3XX
	MultipleChoices_300(300, "Multiple Choices"),
        MovedPermanently_301(301, "Moved Permanently"),
        Found_302(302, "Found"),
        SeeOther_303(303, "See Other"),
        NotModified_304(304, "Not Modified"),

        /** @deprecated Not for use in new websites. */
        @Deprecated
        UseProxy_305(305, "Use Proxy"),

        /** @deprecated Reserved and no longer used. */
        @Deprecated
        Unused_306(306, "(Unused)"),

//4XX
	BadRequest_400(400, "Bad Request"),
        Unauthorized_401(401, "Unauthorized"),
        PaymentRequired_402(402, "Payment Required"),
        Forbidden_403(403, "Forbidden"),
        NotFound_404(404, "Not Found"),
        MethodNotAllowed_405(405, "Method Not Allowed"),
        NotAcceptable_406(406, "Not Acceptable"),
        ProxyAuthenticationRequired_407(407, "Proxy Authentication Required"),
        RequestTimeout_408(408, "Request Timeout"),
        Conflict_409(409, "Conflict"),
        Gone_410(410, "Gone"),
        LengthRequired_411(411, "Length Required"),
        PreconditionFailed_412(412, "Precondition Failed"),
        ContentTooLarge_413(413, "Content Too Large"),
        URITooLong_414(414, "URI Too Long"),
        UnsupportedMediaType_415(415, "Unsupported Media Type"),
        RangeNotSatisfiable_416(416, "Range Not Satisfiable"),
        ExpectationFailed_417(417, "Expectation Failed"),
        ImATeapot_418(418, "I'm a Teapot"),
        MisdirectedRequest_421(421, "Misdirected Request"),
        UnprocessableContent_422(422, "Unprocessable Content"),
        Locked_423(423, "Locked"),
        FailedDependency_424(424, "Failed Dependency"),
        TooEarly_425(425, "Too Early"),
        UpgradeRequired_426(426, "Upgrade Required"),
        PreconditionRequired_428(428, "Precondition Required"),
        TooManyRequests_429(429, "Too Many Requests"),
        RequestHeaderFieldsTooLarge_431(431, "Request Header Fields Too Large"),
        UnavailableForLegalReasons_451(451, "Unavailable For Legal Reasons"),

//5XX
	InternalServerError_500(500, "Internal Server Error"),
        NotImplemented_501(501, "Not Implemented"),
        BadGateway_502(502, "Bad Gateway"),
        ServiceUnavailable_503(503, "Service Unavailable"),
        GatewayTimeout_504(504, "Gateway Timeout"),
        HTTPVersionNotSupported_505(505, "HTTP Version Not Supported"),
        VariantAlsoNegotiates_506(506, "Variant Also Negotiates"),
        InsufficientStorage_507(507, "Insufficient Storage"),
        LoopDetected_508(508, "Loop Detected"),
        NotExtended_510(510, "Not Extended"),
        NetworkAuthenticationRequired_511(511, "Network Authentication Required");

//
        private int statusCode;
        private String reasonPhrase;

        Status(int statusCode, String reasonPhrase) {
            this.statusCode = statusCode;
            this.reasonPhrase = reasonPhrase;
        }

        public int getStatusCode() {
            return statusCode;
        }

        public String getReasonPhrase() {
            return reasonPhrase;
        }
}
