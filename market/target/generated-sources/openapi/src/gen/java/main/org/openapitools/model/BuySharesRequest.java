package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * BuySharesRequest
 */

@JsonTypeName("buyShares_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-04-23T17:25:56.145217+01:00[Europe/Dublin]", comments = "Generator version: 7.12.0")
public class BuySharesRequest {

  private Integer quantity;

  public BuySharesRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public BuySharesRequest(Integer quantity) {
    this.quantity = quantity;
  }

  public BuySharesRequest quantity(Integer quantity) {
    this.quantity = quantity;
    return this;
  }

  /**
   * Number of shares to trade.
   * @return quantity
   */
  @NotNull 
  @Schema(name = "quantity", description = "Number of shares to trade.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("quantity")
  public Integer getQuantity() {
    return quantity;
  }

  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BuySharesRequest buySharesRequest = (BuySharesRequest) o;
    return Objects.equals(this.quantity, buySharesRequest.quantity);
  }

  @Override
  public int hashCode() {
    return Objects.hash(quantity);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BuySharesRequest {\n");
    sb.append("    quantity: ").append(toIndentedString(quantity)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

