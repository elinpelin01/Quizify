
window.onSpotifyWebPlaybackSDKReady = () => {
    const player = new Spotify.Player({
        name: "Quizify",
        getOAuthToken: async (callback) => {
            const response = await fetch("/api/token");
            const data = await response.json();
            callback(data.accessToken);
        },
        volume: 0.5
    });

    console.log(player);
};
