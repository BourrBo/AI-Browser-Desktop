// FUN_14001e344 @ 14001e344

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 * FUN_14001e344(undefined8 *param_1,longlong param_2)

{
  undefined8 uVar1;
  short *psVar2;
  undefined8 *puVar3;
  LPVOID pvVar4;
  undefined1 auStack_1a8 [32];
  undefined4 local_188;
  HMODULE local_180;
  undefined8 *local_178;
  ulonglong local_170;
  undefined8 *local_160;
  longlong local_158;
  undefined1 local_150 [128];
  undefined **local_d0 [12];
  LPVOID local_70;
  undefined8 uStack_68;
  undefined8 local_60;
  ulonglong uStack_58;
  LPVOID local_50;
  undefined8 uStack_48;
  undefined8 local_40;
  ulonglong uStack_38;
  longlong local_30 [4];
  ulonglong local_10;
  
  local_10 = DAT_140071348 ^ (ulonglong)auStack_1a8;
  uStack_68 = 0;
  local_60 = _DAT_140055c10;
  uStack_58 = _UNK_140055c18;
  local_70 = (LPVOID)0x0;
  local_188 = 4;
  local_160 = param_1;
  FUN_1400045c0(param_2 + 8,(longlong *)&local_178);
  if (local_178 != (undefined8 *)0x0) {
    FID_conflict_assign((longlong *)&local_70,local_178,local_170);
  }
  psVar2 = (short *)FUN_1400233d0(local_30);
  FUN_140018b94(param_1,psVar2,(short *)&local_70);
  FID_conflict__Tidy_deallocate(local_30);
  if (7 < uStack_58) {
    pvVar4 = local_70;
    if ((0xfff < uStack_58 * 2 + 2) &&
       (pvVar4 = *(LPVOID *)((longlong)local_70 + -8),
       0x1f < (ulonglong)((longlong)local_70 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  local_60 = _DAT_140055c10;
  uStack_58 = _UNK_140055c18;
  local_70 = (LPVOID)((ulonglong)local_70 & 0xffffffffffff0000);
  FUN_140002e14(&local_158,1);
  puVar3 = param_1;
  if (7 < (ulonglong)param_1[3]) {
    puVar3 = (undefined8 *)*param_1;
  }
  FUN_14000230c(&local_158,puVar3,param_1[2]);
  uStack_48 = 0;
  local_40 = _DAT_140055c10;
  uStack_38 = _UNK_140055c18;
  local_50 = (LPVOID)0x0;
  local_188 = 0x23;
  FUN_1400045c0((longlong)local_150,(longlong *)&local_178);
  if (local_178 != (undefined8 *)0x0) {
    FID_conflict_assign((longlong *)&local_50,local_178,local_170);
  }
  puVar3 = FUN_14001e6bc(&local_180,(LPCWSTR)&local_50);
  uVar1 = *puVar3;
  *puVar3 = 0;
  param_1[4] = uVar1;
  if (local_180 != (HMODULE)0x0) {
    FreeLibrary(local_180);
  }
  if (7 < uStack_38) {
    pvVar4 = local_50;
    if ((0xfff < uStack_38 * 2 + 2) &&
       (pvVar4 = *(LPVOID *)((longlong)local_50 + -8),
       0x1f < (ulonglong)((longlong)local_50 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  local_40 = _DAT_140055c10;
  uStack_38 = _UNK_140055c18;
  local_50 = (LPVOID)((ulonglong)local_50 & 0xffffffffffff0000);
  FUN_140003a14((longlong)local_d0);
  local_d0[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_d0);
  return param_1;
}

