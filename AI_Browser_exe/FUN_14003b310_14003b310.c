// FUN_14003b310 @ 14003b310

undefined1 (*) [32] FUN_14003b310(undefined1 (*param_1) [32],short *param_2,ulonglong param_3)

{
  ulong uVar1;
  int iVar2;
  undefined1 (*pauVar3) [32];
  short *local_res8;
  undefined1 (*local_38) [32];
  ulonglong local_30;
  undefined1 (*local_28) [32];
  ulonglong local_20;
  undefined8 local_18;
  char local_10;
  
  if ((param_2 == (short *)0x0) || (*param_2 == 0)) {
    iVar2 = 0x7fffffff;
    if (param_3 < 0x7fffffff) {
      iVar2 = (int)param_3;
    }
    pauVar3 = (undefined1 (*) [32])FUN_14003b5b4(param_1,iVar2);
  }
  else {
    local_18 = 0;
    local_10 = '\0';
    local_res8 = param_2;
    if (param_1 == (undefined1 (*) [32])0x0) {
      local_38 = (undefined1 (*) [32])0x0;
      local_30 = 0;
      local_28 = (LPVOID)0x0;
      local_20 = 0;
      FUN_14003b154((longlong)&local_38,&local_res8);
      pauVar3 = FUN_14003b22c(&local_38);
      if (local_10 != '\0') {
        FUN_14002d0c8(local_28);
      }
    }
    else {
      local_38 = param_1;
      local_30 = param_3;
      local_28 = param_1;
      local_20 = param_3;
      uVar1 = FUN_14003b0e0((longlong)&local_38,&local_res8);
      pauVar3 = (undefined1 (*) [32])0x0;
      if (uVar1 == 0) {
        pauVar3 = param_1;
      }
    }
  }
  return pauVar3;
}

