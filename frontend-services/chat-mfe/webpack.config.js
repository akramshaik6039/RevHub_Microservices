const ModuleFederationPlugin = require("webpack/lib/container/ModuleFederationPlugin");

module.exports = {
  output: {
    uniqueName: "chatMfe",
    publicPath: "auto"
  },
  optimization: {
    runtimeChunk: false
  },
  experiments: {
    outputModule: true
  },
  plugins: [
    new ModuleFederationPlugin({
      name: "chatMfe",
      filename: "remoteEntry.js",
      exposes: {
        './Routes': './src/app/chat.routes.ts',
        './ChatModule': './src/app/chat/chat.module.ts'
      },
      shared: {
        "@angular/core": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "@angular/common": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "@angular/router": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "@angular/forms": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "rxjs": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "sockjs-client": { singleton: true, requiredVersion: 'auto' },
        "stompjs": { singleton: true, requiredVersion: 'auto' }
      }
    })
  ],
};
