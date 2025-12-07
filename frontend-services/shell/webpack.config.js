const { ModuleFederationPlugin } = require("@module-federation/webpack");
const mf = require("@angular-architects/module-federation/webpack");
const path = require("path");

const sharedMappings = new mf.SharedMappings();
sharedMappings.register(path.join(__dirname, 'tsconfig.json'), []);

module.exports = {
  output: {
    uniqueName: "shell",
    publicPath: "auto"
  },
  optimization: {
    runtimeChunk: false
  },
  resolve: {
    alias: {
      ...sharedMappings.getAliases(),
    }
  },
  plugins: [
    new ModuleFederationPlugin({
      remotes: {
        "authMfe": "authMfe@http://localhost:4201/remoteEntry.js",
        "feedMfe": "feedMfe@http://localhost:4202/remoteEntry.js",
        "profileMfe": "profileMfe@http://localhost:4203/remoteEntry.js",
        "chatMfe": "chatMfe@http://localhost:4204/remoteEntry.js",
        "notificationsMfe": "notificationsMfe@http://localhost:4205/remoteEntry.js"
      },
      shared: {
        "@angular/core": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "@angular/common": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "@angular/common/http": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "@angular/router": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "@angular/forms": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "rxjs": { singleton: true, strictVersion: true, requiredVersion: 'auto' },
        "sockjs-client": { singleton: true, requiredVersion: 'auto' },
        "stompjs": { singleton: true, requiredVersion: 'auto' },
        ...sharedMappings.getDescriptors()
      }
    }),
    sharedMappings.getPlugin()
  ],
};
