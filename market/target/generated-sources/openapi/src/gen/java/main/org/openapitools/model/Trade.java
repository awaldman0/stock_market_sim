package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.math.BigDecimal;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * Trade
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-04-23T17:25:56.145217+01:00[Europe/Dublin]", comments = "Generator version: 7.12.0")
public class Trade {

  private Integer clientId;

  private Integer companyId;

  private String companyName;

  private BigDecimal quantityPurchased;

  private BigDecimal sharePrice;

  public Trade() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Trade(Integer clientId, Integer companyId, String companyName, BigDecimal quantityPurchased, BigDecimal sharePrice) {
    this.clientId = clientId;
    this.companyId = companyId;
    this.companyName = companyName;
    this.quantityPurchased = quantityPurchased;
    this.sharePrice = sharePrice;
  }

  public Trade clientId(Integer clientId) {
    this.clientId = clientId;
    return this;
  }

  /**
   * Get clientId
   * @return clientId
   */
  @NotNull 
  @Schema(name = "clientId", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("clientId")
  public Integer getClientId() {
    return clientId;
  }

  public void setClientId(Integer clientId) {
    this.clientId = clientId;
  }

  public Trade companyId(Integer companyId) {
    this.companyId = companyId;
    return this;
  }

  /**
   * Get companyId
   * @return companyId
   */
  @NotNull 
  @Schema(name = "companyId", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("companyId")
  public Integer getCompanyId() {
    return companyId;
  }

  public void setCompanyId(Integer companyId) {
    this.companyId = companyId;
  }

  public Trade companyName(String companyName) {
    this.companyName = companyName;
    return this;
  }

  /**
   * Get companyName
   * @return companyName
   */
  @NotNull 
  @Schema(name = "companyName", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("companyName")
  public String getCompanyName() {
    return companyName;
  }

  public void setCompanyName(String companyName) {
    this.companyName = companyName;
  }

  public Trade quantityPurchased(BigDecimal quantityPurchased) {
    this.quantityPurchased = quantityPurchased;
    return this;
  }

  /**
   * Get quantityPurchased
   * @return quantityPurchased
   */
  @NotNull @Valid 
  @Schema(name = "quantityPurchased", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("quantityPurchased")
  public BigDecimal getQuantityPurchased() {
    return quantityPurchased;
  }

  public void setQuantityPurchased(BigDecimal quantityPurchased) {
    this.quantityPurchased = quantityPurchased;
  }

  public Trade sharePrice(BigDecimal sharePrice) {
    this.sharePrice = sharePrice;
    return this;
  }

  /**
   * Get sharePrice
   * @return sharePrice
   */
  @NotNull @Valid 
  @Schema(name = "sharePrice", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sharePrice")
  public BigDecimal getSharePrice() {
    return sharePrice;
  }

  public void setSharePrice(BigDecimal sharePrice) {
    this.sharePrice = sharePrice;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Trade trade = (Trade) o;
    return Objects.equals(this.clientId, trade.clientId) &&
        Objects.equals(this.companyId, trade.companyId) &&
        Objects.equals(this.companyName, trade.companyName) &&
        Objects.equals(this.quantityPurchased, trade.quantityPurchased) &&
        Objects.equals(this.sharePrice, trade.sharePrice);
  }

  @Override
  public int hashCode() {
    return Objects.hash(clientId, companyId, companyName, quantityPurchased, sharePrice);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Trade {\n");
    sb.append("    clientId: ").append(toIndentedString(clientId)).append("\n");
    sb.append("    companyId: ").append(toIndentedString(companyId)).append("\n");
    sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
    sb.append("    quantityPurchased: ").append(toIndentedString(quantityPurchased)).append("\n");
    sb.append("    sharePrice: ").append(toIndentedString(sharePrice)).append("\n");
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

