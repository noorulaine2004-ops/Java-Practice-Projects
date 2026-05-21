public class HttpRequest {
    private final String url;
    private final String method;
    private final int timeout;
    private final String[] headers;

    private HttpRequest (Builder builder){
        this.url=builder.url;
        this.method=builder.method;
        this.timeout=builder.timeout;
        this.headers=builder.headers;
    }
    
    @Override
    public String toString(){
        return  method+" "+url+" [ timeout:" +timeout+"s, headers= "+headers.length+"] ";
    }

    public static class Builder{
          private final String url;
          private String method="GET";
          private int timeout=30;
          private String[] headers={};

        public Builder(String url){
            this.url=url;
        }
        public Builder method(String method){
            this.method=method;
            return this;
        }
        public Builder timeout(int timeout){
            this.timeout=timeout;
            return this;
        }
        public Builder headers(String... headers){
            this.headers=headers;
            return this;
        }
        public HttpRequest build(){
            return new HttpRequest(this);
        }
    }

    public static void main(String[] args){
        var request1 = new HttpRequest.Builder("https://api.demo1.com").build();
        var request2 = new HttpRequest.Builder("https://api.demo2.com").method("POST").headers("Letters: abc...xyz","Numbers: 123...").build();
        var request3 = new HttpRequest.Builder("https://api.demo2.com").timeout(60).build();
        System.out.println(request1);
        System.out.println(request2);
        System.out.println(request3);
    }
}