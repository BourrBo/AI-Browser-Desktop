// FUN_14001c59c @ 14001c59c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_14001c59c(longlong param_1,ushort *param_2)

{
  LPVOID pvVar1;
  longlong *plVar2;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar3;
  LPVOID pvVar4;
  undefined8 ****ppppuVar5;
  ushort *puVar6;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar7;
  undefined1 auStack_1d8 [32];
  undefined4 local_1b8;
  undefined8 *local_1b0;
  ulonglong local_1a8;
  longlong local_198;
  undefined1 local_190 [128];
  undefined **local_110 [13];
  undefined8 ***local_a8;
  undefined8 uStack_a0;
  ulonglong local_98;
  ulonglong local_90;
  LPVOID local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  ulonglong uStack_70;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> local_68;
  undefined7 uStack_67;
  undefined8 local_58;
  ulonglong uStack_50;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStack_1d8;
  local_1b8 = 0;
  uStack_a0 = 0;
  local_98 = 0;
  local_90 = 7;
  local_a8 = (undefined8 ****)0x0;
  FUN_14001d7d4(param_2,&local_a8);
  FUN_140002e14(&local_198,1);
  plVar2 = FUN_14001c2c4(&local_198,0x5b);
  ppppuVar5 = &local_a8;
  if (7 < local_90) {
    ppppuVar5 = (undefined8 ****)local_a8;
  }
  plVar2 = FUN_14000230c(plVar2,ppppuVar5,local_98);
  puVar6 = param_2 + 0x20;
  if (7 < *(ulonglong *)(param_2 + 0x2c)) {
    puVar6 = *(ushort **)(param_2 + 0x20);
  }
  plVar2 = FUN_14000230c(plVar2,puVar6,*(ulonglong *)(param_2 + 0x28));
  plVar2 = FUN_14001c2c4(plVar2,0x3a);
  plVar2 = FUN_140009d98(plVar2,*(undefined4 *)(param_2 + 0x30));
  plVar2 = FUN_140012c04(plVar2,(undefined1 (*) [32])&DAT_140056e08);
  puVar6 = param_2 + 0x34;
  if (7 < *(ulonglong *)(param_2 + 0x40)) {
    puVar6 = *(ushort **)(param_2 + 0x34);
  }
  plVar2 = FUN_14000230c(plVar2,puVar6,*(ulonglong *)(param_2 + 0x3c));
  plVar2 = FUN_14001c2c4(plVar2,0x29);
  plVar2 = FUN_14001c2c4(plVar2,0x5d);
  plVar2 = FUN_14001c2c4(plVar2,10);
  plVar2 = FUN_14001c2c4(plVar2,9);
  puVar6 = param_2 + 0x10;
  if (7 < *(ulonglong *)(param_2 + 0x1c)) {
    puVar6 = *(ushort **)(param_2 + 0x10);
  }
  plVar2 = FUN_14000230c(plVar2,puVar6,*(ulonglong *)(param_2 + 0x18));
  puVar6 = param_2 + 0x44;
  plVar2 = FUN_140012c04(plVar2,(undefined1 (*) [32])&DAT_140056e00);
  if (7 < *(ulonglong *)(param_2 + 0x50)) {
    puVar6 = *(ushort **)puVar6;
  }
  FUN_14000230c(plVar2,puVar6,*(ulonglong *)(param_2 + 0x4c));
  uStack_80 = 0;
  local_78 = _DAT_140055c10;
  uStack_70 = _UNK_140055c18;
  local_88 = (LPVOID)0x0;
  local_1b8 = 2;
  FUN_1400045c0((longlong)local_190,(longlong *)&local_1b0);
  if (local_1b0 != (undefined8 *)0x0) {
    FID_conflict_assign((longlong *)&local_88,local_1b0,local_1a8);
  }
  pbVar3 = FUN_140024a6c(&local_68,(LPCWSTR)&local_88);
  pbVar7 = pbVar3;
  if (0xf < *(ulonglong *)(pbVar3 + 0x18)) {
    pbVar7 = *(basic_string<char,std::char_traits<char>,std::allocator<char>_> **)pbVar3;
  }
  plVar2 = FUN_14001309c(*(longlong **)(param_1 + 8),pbVar7,*(ulonglong *)(pbVar3 + 0x10));
  FUN_14001bc48(plVar2);
  if (0xf < uStack_50) {
    pvVar1 = (LPVOID)CONCAT71(uStack_67,local_68);
    pvVar4 = pvVar1;
    if ((0xfff < uStack_50 + 1) &&
       (pvVar4 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  local_58 = _DAT_140056300;
  uStack_50 = _UNK_140056308;
  local_68 = (basic_string<char,std::char_traits<char>,std::allocator<char>_>)0x0;
  if (7 < uStack_70) {
    pvVar4 = local_88;
    if ((0xfff < uStack_70 * 2 + 2) &&
       (pvVar4 = *(LPVOID *)((longlong)local_88 + -8),
       0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  FUN_140003a14((longlong)local_110);
  local_110[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_110);
  if (7 < local_90) {
    ppppuVar5 = (undefined8 ****)local_a8;
    if ((0xfff < local_90 * 2 + 2) &&
       (ppppuVar5 = (undefined8 ****)local_a8[-1],
       0x1f < (ulonglong)((longlong)local_a8 + (-8 - (longlong)ppppuVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppuVar5);
  }
  return;
}

