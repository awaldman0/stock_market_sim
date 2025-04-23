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
 * Company
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-04-23T17:25:56.145217+01:00[Europe/Dublin]", comments = "Generator version: 7.12.0")
public class Company {

  private Integer id;

  private String name;

  private BigDecimal sharePrice;

  private @Nullable BigDecimal shareMultiplier;

  private Integer numShares;

  public Company() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Company(Integer id, String name, BigDecimal sharePrice, Integer numShares) {
    this.id = id;
    this.name = name;
    this.sharePrice = sharePrice;
    this.numShares = numShares;
  }

  public Company id(Integer id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  @NotNull 
  @Schema(name = "id", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public Company name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  @NotNull 
  @Schema(name = "name", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Company sharePrice(BigDecimal sharePrice) {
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

  public Company shareMultiplier(BigDecimal shareMultiplier) {
    this.shareMultiplier = shareMultiplier;
    return this;
  }

  /**
   * Get shareMultiplier
   * @return shareMultiplier
   */
  @Valid 
  @Schema(name = "shareMultiplier", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("shareMultiplier")
  public BigDecimal getShareMultiplier() {
    return shareMultiplier;
  }

  public void setShareMultiplier(BigDecimal shareMultiplier) {
    this.shareMultiplier = shareMultiplier;
  }

  public Company numShares(Integer numShares) {
    this.numShares = numShares;
    return this;
  }

  /**
   * Get numShares
   * @return numShares
   */
  @NotNull 
  @Schema(name = "numShares", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("numShares")
  public Integer getNumShares() {
    return numShares;
  }

  public void setNumShares(Integer numShares) {
    this.numShares = numShares;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Company company = (Company) o;
    return Objects.equals(this.id, company.id) &&
        Objects.equals(this.name, company.name) &&
        Objects.equals(this.sharePrice, company.sharePrice) &&
        Objects.equals(this.shareMultiplier, company.shareMultiplier) &&
        Objects.equals(this.numShares, company.numShares);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, sharePrice, shareMultiplier, numShares);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Company {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    sharePrice: ").append(toIndentedString(sharePrice)).append("\n");
    sb.append("    shareMultiplier: ").append(toIndentedString(shareMultiplier)).append("\n");
    sb.append("    numShares: ").append(toIndentedString(numShares)).append("\n");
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

