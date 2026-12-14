// FUN_140041bc0 @ 140041bc0

void FUN_140041bc0(wchar_t *param_1,int param_2)

{
  LCID LVar1;
  FARPROC pFVar2;
  
  pFVar2 = FUN_14004172c(0xc,"GetUserDefaultLocaleName",(uint *)&DAT_140060c10,
                         (uint *)"GetUserDefaultLocaleName");
  if (pFVar2 == (FARPROC)0x0) {
    LVar1 = GetUserDefaultLCID();
    FUN_140041d00(LVar1,param_1,param_2,0);
  }
  else {
    (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1,param_2);
  }
  return;
}

