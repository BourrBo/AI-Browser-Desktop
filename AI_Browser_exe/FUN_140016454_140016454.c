// FUN_140016454 @ 140016454

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140016454(undefined8 *param_1,longlong *param_2)

{
  char *pcVar1;
  LPVOID pvVar2;
  undefined1 auStack_168 [32];
  undefined4 local_148;
  undefined8 *local_140;
  ulonglong local_138;
  longlong local_128;
  undefined1 local_120 [128];
  undefined **local_a0 [12];
  LPVOID local_40;
  undefined8 uStack_38;
  undefined8 local_30;
  ulonglong uStack_28;
  ulonglong local_20;
  
  local_20 = DAT_140071348 ^ (ulonglong)auStack_168;
  local_148 = 0;
  FUN_140002e14(&local_128,1);
  FUN_1400012f0(&local_128,"Exception with message \'");
  pcVar1 = (char *)(**(code **)(*param_2 + 8))(param_2);
  FUN_1400012f0(&local_128,pcVar1);
  FUN_1400012f0(&local_128,"\' caught");
  uStack_38 = 0;
  local_30 = _DAT_140055c10;
  uStack_28 = _UNK_140055c18;
  local_40 = (LPVOID)0x0;
  local_148 = 4;
  FUN_1400045c0((longlong)local_120,(longlong *)&local_140);
  if (local_140 != (undefined8 *)0x0) {
    FID_conflict_assign((longlong *)&local_40,local_140,local_138);
  }
  FUN_14001632c(param_1,(longlong *)&local_40);
  if (7 < uStack_28) {
    pvVar2 = local_40;
    if ((0xfff < uStack_28 * 2 + 2) &&
       (pvVar2 = *(LPVOID *)((longlong)local_40 + -8),
       0x1f < (ulonglong)((longlong)local_40 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  local_30 = _DAT_140055c10;
  uStack_28 = _UNK_140055c18;
  local_40 = (LPVOID)((ulonglong)local_40 & 0xffffffffffff0000);
  FUN_140003a14((longlong)local_a0);
  local_a0[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_a0);
  return;
}

