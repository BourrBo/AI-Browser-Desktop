// FUN_14000fb44 @ 14000fb44

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 *
FUN_14000fb44(undefined8 param_1,undefined8 *param_2,undefined4 *param_3,longlong param_4,
             short param_5,uint param_6)

{
  uint uVar1;
  int iVar2;
  byte *pbVar3;
  byte bVar4;
  undefined1 auStackY_c8 [32];
  undefined4 local_88;
  undefined4 uStack_84;
  undefined4 uStack_80;
  undefined4 uStack_7c;
  undefined1 local_78;
  byte local_77 [15];
  wchar_t local_68 [32];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStackY_c8;
  local_88 = *param_3;
  uStack_84 = param_3[1];
  uStack_80 = param_3[2];
  uStack_7c = param_3[3];
  local_78 = 0x25;
  uVar1 = *(uint *)(param_4 + 0x18);
  pbVar3 = local_77;
  if ((uVar1 >> 5 & 1) != 0) {
    pbVar3 = local_77 + 1;
    local_77[0] = 0x2b;
  }
  if ((uVar1 & 8) != 0) {
    *pbVar3 = 0x23;
    pbVar3 = pbVar3 + 1;
  }
  *pbVar3 = 0x6c;
  if ((uVar1 & 0xe00) == 0x400) {
    bVar4 = 0x6f;
  }
  else if ((uVar1 & 0xe00) == 0x800) {
    bVar4 = ~((char)uVar1 << 3) & 0x20U | 0x58;
  }
  else {
    bVar4 = 0x75;
  }
  pbVar3[1] = bVar4;
  pbVar3[2] = 0;
  iVar2 = FID_conflict__sprintf_p(local_68,0x40,(wchar_t *)&local_78,(ulonglong)param_6);
  FUN_14000e350(param_1,param_2,(undefined8 *)&local_88,param_4,param_5,(char *)local_68,
                (longlong)iVar2);
  return param_2;
}

