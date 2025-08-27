package per.nonobeam.webcommon;

import com.fasterxml.jackson.annotation.JsonValue;

public interface ErrorCode {
  Integer getHttpStatusCode();

  @JsonValue
  String getSystemCode();
}
