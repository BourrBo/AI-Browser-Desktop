// FUN_140041984 @ 140041984

void FUN_140041984(ushort *param_1,DWORD param_2,PCNZWCH param_3,int param_4,PCNZWCH param_5,
                  int param_6,undefined8 param_7,undefined8 param_8,undefined8 param_9)

{
  LCID Locale;
  FARPROC pFVar1;
  
  pFVar1 = FUN_14004172c(1,"CompareStringEx",(uint *)&DAT_140060b90,(uint *)"CompareStringEx");
  if (pFVar1 == (FARPROC)0x0) {
    Locale = FUN_140041e70(param_1,0);
    CompareStringW(Locale,param_2,param_3,param_4,param_5,param_6);
  }
  else {
    (*(code *)PTR__guard_dispatch_icall_1400553c8)
              (param_1,param_2,param_3,param_4,param_5,param_6,param_7,param_8,param_9);
  }
  return;
}

