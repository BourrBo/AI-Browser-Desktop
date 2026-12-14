// __acrt_eagerly_load_locale_apis @ 140041f00

/* Library Function - Single Match
    __acrt_eagerly_load_locale_apis
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

void __acrt_eagerly_load_locale_apis(void)

{
  FUN_14004172c(0,"AreFileApisANSI",(uint *)&DAT_140060b78,(uint *)&DAT_140060b7c);
  FUN_14004172c(1,"CompareStringEx",(uint *)&DAT_140060b90,(uint *)"CompareStringEx");
  FUN_14004172c(2,"EnumSystemLocalesEx",(uint *)&DAT_140060ba8,(uint *)"EnumSystemLocalesEx");
  FUN_14004172c(4,"GetDateFormatEx",(uint *)&DAT_140060bc8,(uint *)"GetDateFormatEx");
  FUN_14004172c(8,"GetLocaleInfoEx",(uint *)&DAT_140060be0,(uint *)"GetLocaleInfoEx");
  FUN_14004172c(0xb,"GetTimeFormatEx",(uint *)&DAT_140060bf8,(uint *)"GetTimeFormatEx");
  FUN_14004172c(0xc,"GetUserDefaultLocaleName",(uint *)&DAT_140060c10,
                (uint *)"GetUserDefaultLocaleName");
  FUN_14004172c(0x10,"IsValidLocaleName",(uint *)&DAT_140060c40,(uint *)"IsValidLocaleName");
  FUN_14004172c(0x11,"LCMapStringEx",(uint *)&DAT_140060c60,(uint *)"LCMapStringEx");
  FUN_14004172c(0x12,"LCIDToLocaleName",(uint *)&DAT_140060c78,(uint *)"LCIDToLocaleName");
  FUN_14004172c(0x13,"LocaleNameToLCID",(uint *)&DAT_140060c98,(uint *)"LocaleNameToLCID");
  return;
}

