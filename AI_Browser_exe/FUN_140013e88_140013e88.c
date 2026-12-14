// FUN_140013e88 @ 140013e88

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 *
FUN_140013e88(undefined8 param_1,undefined8 *param_2,ulonglong *param_3,longlong param_4,
             byte param_5,byte *param_6,ulonglong param_7)

{
  char cVar1;
  longlong *plVar2;
  LPVOID pvVar3;
  undefined8 uVar4;
  ulonglong uVar5;
  byte bVar6;
  undefined1 uVar7;
  uint uVar8;
  undefined8 *puVar9;
  ulonglong uVar10;
  _Facet_base *p_Var11;
  byte ****ppppbVar12;
  ulonglong *puVar13;
  LPVOID pvVar14;
  byte *pbVar15;
  ulonglong uVar16;
  char *pcVar17;
  longlong lVar18;
  undefined1 auStackY_f8 [32];
  byte local_c4 [12];
  ulonglong local_b8;
  ulonglong uStack_b0;
  _Facet_base *local_a8;
  longlong *local_a0;
  undefined8 local_98;
  undefined8 *local_90;
  byte ***local_88;
  undefined8 uStack_80;
  ulonglong local_78;
  ulonglong local_70;
  char local_68;
  undefined7 uStack_67;
  undefined8 local_58;
  ulonglong uStack_50;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_f8;
  if ((param_7 == 0) || ((*param_6 - 0x2b & 0xfd) != 0)) {
    uVar16 = 0;
  }
  else {
    uVar16 = 1;
  }
  if ((*(uint *)(param_4 + 0x18) & 0x3000) == 0x3000) {
    pbVar15 = &DAT_1400562b8;
    if (((uVar16 + 2 <= param_7) && (param_6[uVar16] == 0x30)) &&
       ((param_6[uVar16 + 1] + 0xa8 & 0xdf) == 0)) {
      uVar16 = uVar16 + 2;
    }
  }
  else {
    pbVar15 = &DAT_1400562b4;
  }
  local_98 = param_1;
  local_90 = param_2;
  local_b8 = FUN_14003a530(param_6,pbVar15);
  local_c4[0] = 0x2e;
  local_c4[1] = 0;
  puVar9 = (undefined8 *)FUN_14003a900();
  local_c4[0] = *(undefined1 *)*puVar9;
  uVar10 = FUN_14003a530(param_6,local_c4);
  plVar2 = *(longlong **)(*(longlong *)(param_4 + 0x40) + 8);
  local_a0 = plVar2;
  (**(code **)(*plVar2 + 8))(plVar2);
  local_a8 = FUN_140009174((longlong)&local_a8);
  if ((plVar2 != (longlong *)0x0) &&
     (puVar9 = (undefined8 *)(**(code **)(*plVar2 + 0x10))(plVar2), puVar9 != (undefined8 *)0x0)) {
    (**(code **)*puVar9)(puVar9);
  }
  local_88 = (byte ***)0x0;
  uStack_80 = 0;
  local_78 = 0;
  local_70 = 0;
  FUN_140008008((undefined1 (*) [32])&local_88,0,param_7);
  ppppbVar12 = &local_88;
  if (0xf < local_70) {
    ppppbVar12 = (byte ****)local_88;
  }
  (**(code **)(*(longlong *)local_a8 + 0x38))(local_a8,param_6,param_6 + param_7,ppppbVar12);
  plVar2 = *(longlong **)(*(longlong *)(param_4 + 0x40) + 8);
  local_a0 = plVar2;
  (**(code **)(*plVar2 + 8))(plVar2);
  p_Var11 = FUN_140013748((longlong)&local_a8);
  if ((plVar2 != (longlong *)0x0) &&
     (puVar9 = (undefined8 *)(**(code **)(*plVar2 + 0x10))(plVar2), puVar9 != (undefined8 *)0x0)) {
    (**(code **)*puVar9)(puVar9,1);
  }
  (**(code **)(*(longlong *)p_Var11 + 0x28))(p_Var11,&local_68);
  bVar6 = (**(code **)(*(longlong *)p_Var11 + 0x20))(p_Var11);
  if (uVar10 != param_7) {
    uVar7 = (**(code **)(*(longlong *)p_Var11 + 0x18))(p_Var11);
    ppppbVar12 = &local_88;
    if (0xf < local_70) {
      ppppbVar12 = (byte ****)local_88;
    }
    *(undefined1 *)((longlong)ppppbVar12 + uVar10) = uVar7;
  }
  if (uVar10 == param_7) {
    uVar10 = local_b8;
  }
  pcVar17 = &local_68;
  if (0xf < uStack_50) {
    pcVar17 = (char *)CONCAT71(uStack_67,local_68);
  }
  while (((uVar5 = local_78, uVar4 = local_98, cVar1 = *pcVar17, cVar1 != '\x7f' && ('\0' < cVar1))
         && ((ulonglong)(longlong)cVar1 < uVar10 - uVar16))) {
    uVar10 = uVar10 - (longlong)cVar1;
    FUN_140015904((longlong *)&local_88,uVar10,1,bVar6);
    if ('\0' < pcVar17[1]) {
      pcVar17 = pcVar17 + 1;
    }
  }
  uVar10 = *(ulonglong *)(param_4 + 0x28);
  if (((longlong)uVar10 < 1) || (uVar10 <= local_78)) {
    lVar18 = 0;
  }
  else {
    lVar18 = uVar10 - local_78;
  }
  uVar8 = *(uint *)(param_4 + 0x18) & 0x1c0;
  local_b8 = *param_3;
  uStack_b0 = param_3[1];
  if (uVar8 == 0x40) {
    ppppbVar12 = &local_88;
    if (0xf < local_70) {
      ppppbVar12 = (byte ****)local_88;
    }
    puVar13 = FUN_140014938(local_98,&local_a8,&local_b8,(byte *)ppppbVar12,uVar16);
  }
  else if (uVar8 == 0x100) {
    ppppbVar12 = &local_88;
    if (0xf < local_70) {
      ppppbVar12 = (byte ****)local_88;
    }
    puVar13 = FUN_140014938(local_98,&local_a8,&local_b8,(byte *)ppppbVar12,uVar16);
    local_b8 = *puVar13;
    uStack_b0 = puVar13[1];
    puVar13 = FUN_1400149ec(uVar4,&local_a8,&local_b8,param_5,lVar18);
    lVar18 = 0;
  }
  else {
    puVar13 = FUN_1400149ec(local_98,&local_a8,&local_b8,param_5,lVar18);
    lVar18 = 0;
    local_b8 = *puVar13;
    uStack_b0 = puVar13[1];
    ppppbVar12 = &local_88;
    if (0xf < local_70) {
      ppppbVar12 = (byte ****)local_88;
    }
    puVar13 = FUN_140014938(uVar4,&local_a8,&local_b8,(byte *)ppppbVar12,uVar16);
  }
  local_b8 = *puVar13;
  uStack_b0 = puVar13[1];
  *param_3 = local_b8;
  param_3[1] = uStack_b0;
  ppppbVar12 = &local_88;
  if (0xf < local_70) {
    ppppbVar12 = (byte ****)local_88;
  }
  puVar13 = FUN_140014938(uVar4,&local_a8,&local_b8,(byte *)((longlong)ppppbVar12 + uVar16),
                          uVar5 - uVar16);
  puVar9 = local_90;
  local_b8 = *puVar13;
  uStack_b0 = puVar13[1];
  *(undefined8 *)(param_4 + 0x28) = 0;
  FUN_1400149ec(uVar4,local_90,&local_b8,param_5,lVar18);
  if (0xf < uStack_50) {
    pvVar3 = (LPVOID)CONCAT71(uStack_67,local_68);
    pvVar14 = pvVar3;
    if ((0xfff < uStack_50 + 1) &&
       (pvVar14 = *(LPVOID *)((longlong)pvVar3 + -8),
       0x1f < (ulonglong)((longlong)pvVar3 + (-8 - (longlong)pvVar14)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar14);
  }
  local_58 = _DAT_140056300;
  uStack_50 = _UNK_140056308;
  local_68 = '\0';
  if (0xf < local_70) {
    ppppbVar12 = (byte ****)local_88;
    if ((0xfff < local_70 + 1) &&
       (ppppbVar12 = (byte ****)local_88[-1],
       0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)ppppbVar12)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppbVar12);
  }
  return puVar9;
}

