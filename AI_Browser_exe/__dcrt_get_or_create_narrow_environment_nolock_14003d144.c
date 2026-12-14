// __dcrt_get_or_create_narrow_environment_nolock @ 14003d144

/* Library Function - Single Match
    __dcrt_get_or_create_narrow_environment_nolock
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

longlong __dcrt_get_or_create_narrow_environment_nolock(void)

{
  undefined8 uVar1;
  longlong lVar2;
  
  lVar2 = DAT_140073f40;
  if ((DAT_140073f40 == 0) &&
     ((DAT_140073f48 == 0 ||
      ((uVar1 = FUN_14003ccd8(), lVar2 = DAT_140073f40, (int)uVar1 != 0 &&
       (uVar1 = FUN_14003d02c(), lVar2 = DAT_140073f40, (int)uVar1 != 0)))))) {
    lVar2 = 0;
  }
  return lVar2;
}

