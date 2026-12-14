// FUN_140006fb4 @ 140006fb4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140006fb4(longlong param_1,int param_2,undefined1 (*param_3) [32],undefined4 param_4,
                  undefined1 (*param_5) [32],longlong param_6)

{
  LPVOID pvVar1;
  undefined1 auStackY_b8 [32];
  undefined8 *local_80;
  ulonglong local_78;
  LPVOID local_68;
  undefined8 uStack_60;
  undefined8 local_58;
  ulonglong uStack_50;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_b8;
  uStack_60 = 0;
  local_58 = _DAT_140055c10;
  uStack_50 = _UNK_140055c18;
  local_68 = (LPVOID)0x0;
  FUN_1400045c0(param_6 + 8,(longlong *)&local_80);
  if (local_80 != (undefined8 *)0x0) {
    FID_conflict_assign((longlong *)&local_68,local_80,local_78);
  }
  FUN_14001c938(param_1,param_2,param_3,param_4,param_5,(longlong *)&local_68);
  if (7 < uStack_50) {
    pvVar1 = local_68;
    if ((0xfff < uStack_50 * 2 + 2) &&
       (pvVar1 = *(LPVOID *)((longlong)local_68 + -8),
       0x1f < (ulonglong)((longlong)local_68 + (-8 - (longlong)pvVar1)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar1);
  }
  return;
}

