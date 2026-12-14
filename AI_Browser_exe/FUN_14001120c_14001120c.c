// FUN_14001120c @ 14001120c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

longlong * FUN_14001120c(longlong *param_1,undefined8 *param_2,ushort param_3)

{
  LPVOID pvVar1;
  undefined1 auStack_68 [40];
  longlong *local_40;
  LPVOID local_38;
  undefined8 uStack_30;
  undefined8 local_28;
  ulonglong uStack_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_68;
  uStack_30 = 0;
  local_28 = _DAT_140055c20;
  uStack_20 = _UNK_140055c28;
  local_38 = (LPVOID)(ulonglong)param_3;
  local_40 = param_1;
  FUN_140008f60(param_1,(undefined8 *)*param_2,(undefined8 *)param_2[1],&local_38);
  if (7 < uStack_20) {
    pvVar1 = local_38;
    if ((0xfff < uStack_20 * 2 + 2) &&
       (pvVar1 = *(LPVOID *)((longlong)local_38 + -8),
       0x1f < (ulonglong)((longlong)local_38 + (-8 - (longlong)pvVar1)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar1);
  }
  return param_1;
}

