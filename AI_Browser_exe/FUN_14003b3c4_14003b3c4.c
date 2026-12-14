// FUN_14003b3c4 @ 14003b3c4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined1 (*) [32] FUN_14003b3c4(uint param_1,undefined1 (*param_2) [32],int param_3)

{
  bool bVar1;
  ulong uVar2;
  ulong *puVar3;
  undefined7 extraout_var;
  undefined1 (*pauVar4) [32];
  longlong lVar5;
  undefined1 auStack_98 [32];
  short *local_78;
  undefined1 (*local_70) [32];
  longlong local_68;
  undefined1 (*local_60) [32];
  longlong local_58;
  undefined8 local_50;
  char local_48;
  short local_40 [4];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStack_98;
  lVar5 = (longlong)param_3;
  if (-1 < param_3) {
    if (param_1 == 0) {
      param_1 = _getdrive();
      if (param_1 != 0) goto LAB_14003b436;
      local_40[0] = 0x2e;
      local_40[1] = 0;
    }
    else {
      bVar1 = FUN_14003b530(param_1);
      if ((int)CONCAT71(extraout_var,bVar1) == 0) {
        puVar3 = __doserrno();
        *puVar3 = 0xf;
        puVar3 = __doserrno();
        *puVar3 = 0xd;
        goto LAB_14003b3fa;
      }
LAB_14003b436:
      local_40[0] = (short)param_1 + 0x40;
      local_40[1] = 0x3a;
      local_40[2] = 0x2e;
      local_40[3] = 0;
    }
    local_58 = lVar5;
    if (param_2 == (undefined1 (*) [32])0x0) {
      local_70 = (undefined1 (*) [32])0x0;
      local_68 = 0;
      local_50 = 0;
      local_60 = _malloc_base(lVar5 * 2);
      local_48 = local_60 != (LPVOID)0x0;
      if (!(bool)local_48) {
        local_58 = 0;
      }
      local_78 = local_40;
      uVar2 = FUN_14003b154((longlong)&local_70,&local_78);
      if (uVar2 != 0) {
        if (local_48 == '\0') {
          return (undefined1 (*) [32])0x0;
        }
        FUN_14002d0c8(local_60);
        return (undefined1 (*) [32])0x0;
      }
      pauVar4 = FUN_14003b22c(&local_70);
      if (local_48 != '\0') {
        FUN_14002d0c8(local_60);
        return pauVar4;
      }
      return pauVar4;
    }
    if (0 < param_3) {
      *(undefined2 *)*param_2 = 0;
      local_78 = local_40;
      local_50 = 0;
      local_48 = 0;
      local_70 = param_2;
      local_68 = lVar5;
      local_60 = param_2;
      uVar2 = FUN_14003b0e0((longlong)&local_70,&local_78);
      if (uVar2 == 0) {
        return param_2;
      }
      return (undefined1 (*) [32])0x0;
    }
  }
  puVar3 = __doserrno();
  *puVar3 = 0x16;
LAB_14003b3fa:
  FUN_14002d030();
  return (undefined1 (*) [32])0x0;
}

