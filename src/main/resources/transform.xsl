<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="3.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
                xmlns:map="http://www.w3.org/2005/xpath-functions/map"
                expand-text="yes">
    <!-- This template is very generic; adapt to your input structure. -->
    <xsl:output method="text" encoding="UTF-8"/>

    <xsl:template match="/orders">
        {
        "orders": [
        <xsl:for-each select="order">
            {
            "id": "<xsl:value-of select="orderId"/>",
            "date": "<xsl:value-of select="orderDate"/>",
            "customer": {
            "name": "<xsl:value-of select="customer/name"/>",
            "email": "<xsl:value-of select="customer/email"/>"
            },
            "items": [
            <xsl:for-each select="items/item">
                {
                "sku": "<xsl:value-of select="sku"/>",
                "qty": <xsl:value-of select="quantity"/>,
                "price": <xsl:value-of select="price"/>
                }<xsl:if test="position() != last()">,</xsl:if>
            </xsl:for-each>
            ]
            }<xsl:if test="position() != last()">,</xsl:if>
        </xsl:for-each>
        ]
        }
    </xsl:template>
</xsl:stylesheet>
