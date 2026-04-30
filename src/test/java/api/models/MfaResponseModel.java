package api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MfaResponseModel {

    private String  status;
    private String  message;
    private MfaData data;

    public String  getStatus()  { return status; }
    public String  getMessage() { return message; }
    public MfaData getData()    { return data; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MfaData {

        private String  via;
        private String  requestId;
        private Integer resendGapSeconds;
        private String  mfaStatus;
        private String  mfaError;
        private String  message;
        private String  trackingIdentifier;
        private Boolean isFirstTimeVisitor;

        public String  getVia()                 { return via; }
        public String  getRequestId()           { return requestId; }
        public Integer getResendGapSeconds()    { return resendGapSeconds; }
        public String  getMfaStatus()           { return mfaStatus; }
        public String  getMfaError()            { return mfaError; }
        public String  getMessage()             { return message; }
        public String  getTrackingIdentifier()  { return trackingIdentifier; }
        public Boolean getIsFirstTimeVisitor()  { return isFirstTimeVisitor; }
    }
}
