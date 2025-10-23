package com.opencart.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.opencart.TestCases.BaseClass;

public class HeaderFooterMenuOptionsPage extends BaseClass{
	//Constructor
	public HeaderFooterMenuOptionsPage(WebDriver rdriver) {

	     driver=rdriver;
	     PageFactory.initElements(rdriver,this);
	}


	public void setSubcategory() {
	WebElement Subcategory=driver.findElement(By.cssSelector("input[value='1'][name='sub_category'"));  //		input[value='1'][name='sub_category']	
	Subcategory.click();
	}
	
	
	public void setcategory() {
		WebElement category=driver.findElement(By.cssSelector("select[name='category_id']"));
	    category.click();
	     }
  
	public void setNewsLetterCol() {
		WebElement NewsLetterCol=driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[2]/aside[1]/div[1]/a[13]"));
		NewsLetterCol.click();
		}
		
	
	//id attribute is not available for this element
	
	
	public void setSortByDropDown() {
		WebElement SortBy=driver.findElement(By.id("input-sort"));
		SortBy.click();
		}                                                         
   
	
    public void setCompareThisProductDirect() throws InterruptedException{
    	Thread.sleep(3000);////*[@id="content"]/div[3]/div/div/div[2]/div[2]/button[3]/i
    	WebElement CompareThisProductDirect=driver.findElement(By.cssSelector("#content > div:nth-child(8) > div > div > div:nth-child(2) > div.button-group > button:nth-child(3) > i"));//.fa.fa-exchange
    	                                                                    //  #content > div:nth-child(8) > div > div > div:nth-child(2) > div.button-group > button:nth-child(3) > i
    	CompareThisProductDirect.click();//#content > div:nth-child(8) > div > div > div:nth-child(2) > div.button-group > button:nth-child(3) > i
    }
   //#content > div:nth-child(8) > div > div > div:nth-child(2) > div.button-group > button:nth-child(3) > i
   // #content > div:nth-child(8) > div > div > div:nth-child(2) > div.button-group > button:nth-child(3) > i
    
    public void setCompareThisProductSearchedProduct() throws InterruptedException{
    	Thread.sleep(3000);
    	WebElement CompareThisProductSearchedProduct=driver.findElement(By.cssSelector("button[class='btn btn-default'] i[class='fa fa-exchange']"));
    	CompareThisProductSearchedProduct.click();
    	
    }
   
    
    
    
    
    public void setCompareThisProductListGridView() throws InterruptedException{
    	//.fa.fa-exchange
    	Thread.sleep(2000);
    	WebElement CompareThisProductListGridView=driver.findElement(By.cssSelector("#content > div:nth-child(8) > div > div > div:nth-child(2) > div.button-group > button:nth-child(3) > i"));
    	CompareThisProductListGridView.click();	//#content > div:nth-child(8) > div > div > div:nth-child(2) > div.button-group > button:nth-child(3) > i
    }//                .fa.fa-exchange
   
    
    //#compare-total
    
    
    
      public void setCompareThisProductDextop(){
    	  WebElement CompareThisProductDextop=driver.findElement(By.cssSelector("div[id='content'] div:nth-child(1) div:nth-child(1) div:nth-child(2) div:nth-child(2) button:nth-child(3) i:nth-child(1)"));
    	CompareThisProductDextop.click();
                 }
    
    
    		public void setCompareThisProductDextopGridView() throws InterruptedException{
    			Thread.sleep(3000);
    	WebElement CompareThisProductDextopGridView=driver.findElement(By.cssSelector("button[type='button'][data-toggle='tooltip'][onclick=\"compare.add('42');\"]"));
    		  CompareThisProductDextopGridView.click();}
   	
    		
    		
    		public void setCompareThisProductDextopHomePage() throws InterruptedException{
    			Thread.sleep(3000);
    	    	WebElement CompareThisProductDextopHomePage=driver.findElement(By.cssSelector("button[type='button'][data-toggle='tooltip'][onclick=\"compare.add('42');\"]"));
    	    	CompareThisProductDextopHomePage.click();
    	    	                            }
    	   	
    	//	a[href='http://localhost/opencart/upload/index.php?route=product/product&product_id=41']
    		
    				 public void SetProductName() 
    				 {
    	    	WebElement ProductName=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/product&product_id=41'"));
    	    	ProductName.click();           
    	                     }
    		
    		
    		//button[type='button'][data-toggle='tooltip'][onclick="compare.add('42');"]
      public void SetProductComparisonDirect() throws InterruptedException {
    	  Thread.sleep(3000);
    	WebElement ProductComparisonDirect=driver.findElement(By.cssSelector("#product-search > div.alert.alert-success.alert-dismissible > a:nth-child(3)"));
    	ProductComparisonDirect.click();           //#product-search > div.alert.alert-success.alert-dismissible > a:nth-child(3)
                     }  //#product-search > div.alert.alert-success.alert-dismissible > a:nth-child(3)
                      //#product-search > div.alert.alert-success.alert-dismissible > a:nth-child(3)
   //#product-search > div.alert.alert-success.alert-dismissible > a:nth-child(3)
      public void SetProductComparisonSearchedProduct() {
    	WebElement ProductComparisonSearchedProduct=driver.findElement(By.cssSelector("#product-product > div.alert.alert-success.alert-dismissible > a:nth-child(2)"));
    	ProductComparisonSearchedProduct.click();//#product-product > div.alert.alert-success.alert-dismissible > a:nth-child(2)
    }//#product-product > div.alert.alert-success.alert-dismissible > a:nth-child(3)
  
    
    public void SetProductComparisonListView() {
    	WebElement ProductComparisonListView=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)"));
    	ProductComparisonListView.click();
    }                  //#list-view > i
  
    //                               a[href='http://localhost/opencart/upload/index.php?route=product/compare']
    
    
    
    public void SetProductComparisonGridView() {
    	WebElement ProductComparisonGridView=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)"));
    ProductComparisonGridView.click();}
    
    
    public void SetProductComparisonDextop() {//   div[class='alert alert-success alert-dismissible'] a:nthchild(2)
    	WebElement ProductComparisonDextop=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[3]/div[2]/div/a"));
    ProductComparisonDextop.click();     ///html/body/div[2]/div/div/div[3]/div[2]/div/a
    	}
    
    
    
    
    
    public void SetProductComparison0OR1Link() throws InterruptedException {
    	Thread.sleep(3000);
    	WebElement ProductComparison0OR1Link=driver.findElement(By.id("compare-total"));
    	ProductComparison0OR1Link.click();
    	}           ///html/body/div[2]/div/div/div[2]/div[2]/div/a                                                            //#compare-total
    //#compare-total  /html/body/div[2]/div/div/div[3]/div[2]/div/a
    
   
    
    public void SetProductComparisonContinueBtn() {
    	WebElement ProductComparisonContinueBtn=driver.findElement(By.cssSelector("a[class='btn btn-default']"));
    	ProductComparisonContinueBtn.click();
    	} 
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /*   direct           body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)
    body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)
    ListView         body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)
    GridView        body > div:nth-child(4) > div:nth-child(2) > a:nth-child(3)
    Dextop     div[class='alert alert-success alert-dismissible'] a:nth-child(2)
    div[class='alert alert-success alert-dismissible'] a:nth-child(2)
   
    //GridView button[type='button'][data-toggle='tooltip'][onclick="compare.add('41');"]
    //Listview button[type='button'][data-toggle='tooltip'][onclick="compare.add('41');"]*/
   
	
    
	
	public void setDextopnavTo() {
	  WebElement DextopnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=20']"));
	  DextopnavTo.click();
	                    }
	  
	  
	  public void setShowAllDextopnavTo() {
	  WebElement ShowAllDextopnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(1) > div:nth-child(2) > a:nth-child(2)"));
	  ShowAllDextopnavTo.click();
	  }
	  
	  public void setLaptopsNoteBooksnavTo() {
	  WebElement LaptopsNoteBooksnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=18']"));
	  LaptopsNoteBooksnavTo.click();
	                     }
	  
	  public void setShowAllLaptopsNoteBooksnavTo() {
	  WebElement ShowAllLaptopsNoteBooksnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(2) > div:nth-child(2) > a:nth-child(2)"));
	  ShowAllLaptopsNoteBooksnavTo.click();
	                     }
	  
	  
	  public void setComponentsnavTo() {
	  WebElement ComponentsnavTo=driver.findElement(By.cssSelector(".dropdown-toggle[href='http://localhost/opencart/upload/index.php?route=product/category&path=25']"));
	  ComponentsnavTo.click();
	 
	                     }
	 
	  
	  
	  
	  public void setShowAllComponentsnavTo() {
	  WebElement ShowAllComponentsnavTo=driver.findElement(By.cssSelector("body > div:nth-child(3) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(3) > div:nth-child(2) > a:nth-child(2)"));
	  ShowAllComponentsnavTo.click();
	  }
	
	
	
	
	
	
	  public void setMACDextopSubCategoryOption() {
		  WebElement MACDextopSubCategoryOption=driver.findElement(By.cssSelector("a:nth-child(3)"));
		  MACDextopSubCategoryOption.click();
		  }
	
	
	  
	  
	  public void setAddToCartMACDextopBTN() {
		  WebElement AddToCartMACDextopBTN=driver.findElement(By.cssSelector("button[type='button'] span[class='hidden-xs hidden-sm hidden-md']"));
		  AddToCartMACDextopBTN.click();
		  } 
	  
	  
	  
	
	//a:nth-child(3)    button[type='button'] span[class='hidden-xs hidden-sm hidden-md']
	
	  //div[class='alert alert-success alert-dismissible'] a:nth-child(2)
	  
	  
	  
	  
	  
	  
	  
	  
	
	
public void setListIMG() {
	
	WebElement ListIMG=driver.findElement(By.cssSelector("#content > div:nth-child(8) > div > div > div.image > a > img")); //img[title='iMac']
	ListIMG.click();//#product-list > div > div > div.image > a > img
                }////html/body/div[2]/div/div/div[1]/div[2]/div[1]/button[2]/i
	//img[title='iMac']
//#content > div:nth-child(8) > div > div > div.image > a > img

public void setListVIEW() {
	
	WebElement ListVIEW=driver.findElement(By.cssSelector("#list-view > i")); //#list-view > i
	ListVIEW.click();
                }       //.fa.fa-exchange

public void setGridVIEW() {
	
	WebElement GridVIEW=driver.findElement(By.cssSelector("#grid-view > i"));
	GridVIEW.click();  //#grid-view > i
                }
//.fa.fa-th.fa.fa-th

//.btn.btn-default[data-toggle='tooltip'][onclick="compare.add('41');"]
//id attribute is not available for this element

public void setGridBtn1() {
	         
	    WebElement GridBtn=driver.findElement(By.cssSelector(".fa.fa-th"));
	    GridBtn.click();   
}
	

public void setFMyAccount() {
	WebElement FMyAccount=driver.findElement(By.cssSelector("body > footer:nth-child(5) > div:nth-child(1) > div:nth-child(1) > div:nth-child(4) > ul:nth-child(2) > li:nth-child(1) > a:nth-child(1)"));
	FMyAccount.click();

}

	
	public void setFOrderHistory() {
	WebElement FOrderHistory=driver.findElement(By.cssSelector("body > footer:nth-child(5) > div:nth-child(1) > div:nth-child(1) > div:nth-child(4) > ul:nth-child(2) > li:nth-child(2) > a:nth-child(1)"));
	FOrderHistory.click();
	
	}
	
	
	public void setFWishList() {
	
	WebElement FWishList=driver.findElement(By.cssSelector("body > footer:nth-child(5) > div:nth-child(1) > div:nth-child(1) > div:nth-child(4) > ul:nth-child(2) > li:nth-child(3) > a:nth-child(1)"));
	FWishList.click();
	
	}
	
	
	public void setFNewsLetter() {
	WebElement FNewsLetter=driver.findElement(By.cssSelector("body > footer:nth-child(5) > div:nth-child(1) > div:nth-child(1) > div:nth-child(4) > ul:nth-child(2) > li:nth-child(4) > a:nth-child(1)"));
	FNewsLetter.click();
	}
	
	
	public void setFBrands() {
	WebElement FBrands=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/manufacturer']"));
	FBrands.click();
	}
	
	
	
	
	
	public void setFGiftCertificates() {
			WebElement FGiftCertificates=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=account/voucher']"));
			FGiftCertificates.click();
			}
			
	
	
	
	
	
	public void setFAffiliate() {
			WebElement FAffiliate=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=affiliate/login']"));
			FAffiliate.click();
			}
			
			
			
			
			
			
			public void setFSpecials() {
					WebElement FSpecials=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/special']"));	
					FSpecials.click();
					}

				
			
			
			
			
			public void setFContactUs() {
							WebElement ContactUs=driver.findElement(By.cssSelector("body > footer:nth-child(5) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > ul:nth-child(2) > li:nth-child(1) > a:nth-child(1)"));	
							ContactUs.click();
							}
					
					
						
	public void setPhoneIconContactUs() {
				WebElement PhoneIcon=driver.findElement(By.cssSelector(".fa.fa-phone"));	
				PhoneIcon.click();
				}
		
			
			
 			
			public void setCheckout() {
				WebElement Checkout=driver.findElement(By.cssSelector("a[title='Checkout']"));	
				Checkout.click();
				
				}
			
			
			public void setCheckoutContinueBtn1() {
				WebElement Checkout=driver.findElement(By.cssSelector("#button-account"));	
				Checkout.click();
				
				}
			
			public void setCheckoutContinueBtn2() {
				WebElement Checkout=driver.findElement(By.cssSelector("#button-register"));	
				Checkout.click();
				
				}
			
		/*	public void setCheckoutContinueBtn3() {
				WebElement Checkout=driver.findElement(By.cssSelector("#button-account"));	
				Checkout.click();
					}*/
			
			
			
			
					
		public void setFReurns() {
		WebElement FReurns=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=account/return/add']"));	
					FReurns.click();
					}
				
							
							
							
							
							public void setFSiteMap() {
							WebElement FSiteMap=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=information/sitemap']"));			
							FSiteMap.click();
							}
					
					
					
					public void setFAboutUs() {
						WebElement FAboutUs=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=information/information&information_id=4']"));
						FAboutUs.click();
						}
					
					
					
					public void setFDelieveryInformation() {
						WebElement FDelieveryInformation=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=information/information&information_id=6']"));
						FDelieveryInformation.click();
						}	
					
					
					public void setFPrivatePolicy() {
						WebElement FPrivatePolicy=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=information/information&information_id=3']"));
						FPrivatePolicy.click();
						}	
					
					
					
					public void setFTermsAndConditions() {
						WebElement FTermsAndConditions=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=information/information&information_id=5']"));
						FTermsAndConditions.click();
						
					}


							
					public void setFListViewBtnDisplay() {
						WebElement FListViewBtnDisplay=driver.findElement(By.cssSelector(".fa.fa-th-list"));
						FListViewBtnDisplay.click();
						
			       }
					
					
					
					
					
					
					
					public void setGridViewBtnDisplay() {
						WebElement GridViewBtnDisplay=driver.findElement(By.cssSelector(".fa.fa-th"));
						GridViewBtnDisplay.click();//#grid-view > i
						
			       }
				
					public void setGridViewBtnDextop() throws InterruptedException {
						Thread.sleep(3000);
						WebElement GridViewBtnDisplay=driver.findElement(By.cssSelector("#grid-view > i"));
						Thread.sleep(3000);
						GridViewBtnDisplay.click();
						
			       }//	#grid-view > i
					
					
					
					public void setFAddToCartDisplay() {
                         WebElement FAddToCartDisplay=driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > div:nth-child(1) > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > button:nth-child(1) > span:nth-child(2)"));
						FAddToCartDisplay.click();
						
			       }
					
					
					
					
					
					
					
					public void setFBrandNameDisplay() {
						WebElement FBrandNameDisplay=driver.findElement(By.cssSelector("a[href='http://localhost/opencart/upload/index.php?route=product/manufacturer/info&manufacturer_id=8']"));
						FBrandNameDisplay.click();
						
			       }
					
					
					
					
					
					
					
					public void setFAddToWishListDisplay() {
						WebElement FAddToWishListDisplay=driver.findElement(By.cssSelector("div[id='content'] div:nth-child(1) div:nth-child(1) div:nth-child(2) div:nth-child(2) button:nth-child(2) i:nth-child(1)"));
						FAddToWishListDisplay.click();
			   
					}
					
					
					
					public void setFSortByDropDownDisplay() {
						WebElement FSortByDropDownDisplay=driver.findElement(By.cssSelector("#input-sort"));
						FSortByDropDownDisplay.click();
						
			       }
			
     
					public void setFProductComparisonBrandsLink() {
						WebElement FProductComparisonBrandsLink=driver.findElement(By.cssSelector("#compare-total"));
						FProductComparisonBrandsLink.click();
			       }
					
					


					public void setFProductComparisonBrandsContinueBtn() {
						WebElement FProductComparisonBrandsContinueBtn=driver.findElement(By.cssSelector("a[class='btn btn-default']"));
						FProductComparisonBrandsContinueBtn.click();
			       }
					
					

					public void setHCurrencyDropDown() {
						WebElement FSortByDropDownDisplay=driver.findElement(By.cssSelector(".fa.fa-caret-down"));
						FSortByDropDownDisplay.click();
						
			       }
					
					
					
					public void setHCurrencyPound() {
						WebElement FSortByDropDownDisplay=driver.findElement(By.cssSelector("button[name='GBP']"));
						FSortByDropDownDisplay.click();
						
			       }	
					
					
					
					
					public void setHCurrencyEuro() {
						WebElement FSortByDropDownDisplay=driver.findElement(By.cssSelector("button[name='EUR']"));
						FSortByDropDownDisplay.click();
						
			       }
					
					
					
					public void setHCurrencyDoller() {
						WebElement HCurrencyDoller=driver.findElement(By.cssSelector("button[name='USD']"));
						HCurrencyDoller.click();
						
			     
					}
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					public void setHShowFieldDisplay() {
						WebElement HShowFieldDisplay=driver.findElement(By.cssSelector("#input-limit"));
						HShowFieldDisplay.click();
						
			     
					}
					
			   
				    public void setCompareThisProductSBrands(){
				    	WebElement CompareThisProductSBrands=driver.findElement(By.cssSelector("div[id='content'] div:nth-child(1) div:nth-child(1) div:nth-child(2) div:nth-child(2) button:nth-child(3) i:nth-child(1)"));
				    	CompareThisProductSBrands.click();
				    	
		            }
				    
				    
				    
				    
				    
				    
				    
				    public void setProductThumbnailBrands(){
				    	WebElement CompareThisProductSBrands=driver.findElement(By.cssSelector("div[id='content'] div:nth-child(1) div:nth-child(1) div:nth-child(2) div:nth-child(2) button:nth-child(3) i:nth-child(1)"));
				    	CompareThisProductSBrands.click();
				    	
		            }
				    
				    
               }
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

