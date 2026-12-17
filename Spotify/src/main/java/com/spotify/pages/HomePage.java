package com.spotify.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(xpath = "//input[@placeholder='What do you want to play?']")
	private WebElement searchSongTxtBox;
	
	@FindBy(xpath = "(//span[text()='Pesamale'])[1]")
	private WebElement selectSongNameLink;
	
	@FindBy(xpath = "//button[@aria-label='More options for Pesamale']")
	private WebElement songMoreOptionsThreeDots;
	
	@FindBy(xpath = "//span[text()='Add to playlist']")
	private WebElement songAddToPlaylistLink;
	
	@FindBy(xpath = "//span[text()='New playlist']")
	private WebElement songAddToNewPlaylistLink;
	
	@FindBy(xpath = "//div[contains(@aria-describedby,'onClickHintspotify:playlist')]")
	private WebElement playlistLink;
	
	@FindBy(xpath = "//button[@aria-label='More options for Pesamale']")
	private WebElement songMoreOptionsThreeDotsInPlaylist;
	
	@FindBy(xpath = "//span[text()='Delete']")
	private WebElement deleteLink;
	
	@FindBy(xpath = "//span[text()='Delete']")
	private WebElement deleteBtn;
	
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getSearchSongTxtBox() {
		return searchSongTxtBox;
	}


	public WebElement getSelectSongNameLink() {
		return selectSongNameLink;
	}


	public WebElement getSongMoreOptionsThreeDots() {
		return songMoreOptionsThreeDots;
	}


	public WebElement getSongAddToPlaylistLink() {
		return songAddToPlaylistLink;
	}


	public WebElement getSongAddToNewPlaylistLink() {
		return songAddToNewPlaylistLink;
	}


	public WebElement getPlaylistLink() {
		return playlistLink;
	}


	public WebElement getSongMoreOptionsThreeDotsInPlaylist() {
		return songMoreOptionsThreeDotsInPlaylist;
	}


	public WebElement getDeleteLink() {
		return deleteLink;
	}


	public WebElement getDeleteBtn() {
		return deleteBtn;
	}
	
	
}
