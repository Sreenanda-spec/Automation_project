package com.spotify.testscripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Keys;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.spotify.generic.BaseClass;

@Listeners(com.spotify.generic.ListenerImplementation.class)
public class PlayListModule extends BaseClass{
	@Test
	public void addSongToPlaylist() throws EncryptedDocumentException, IOException {
		String songName = futlis.getExcelData("PlaylistModule", 1, 1);
		homePage.getSearchSongTxtBox().sendKeys(songName,Keys.ENTER);
		homePage.getSelectSongNameLink().sendKeys(songName);
		homePage.getSongMoreOptionsThreeDots().click();
		homePage.getSongAddToPlaylistLink().click();
		homePage.getSongAddToNewPlaylistLink().click();
		homePage.getPlaylistLink().click();
		homePage.getSongMoreOptionsThreeDotsInPlaylist().click();
		homePage.getDeleteLink().click();
		homePage.getDeleteBtn().click();
	}
}