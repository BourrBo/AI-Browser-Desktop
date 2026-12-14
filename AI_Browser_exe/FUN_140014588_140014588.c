// FUN_140014588 @ 140014588

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 *
FUN_140014588(undefined8 param_1,undefined8 *param_2,undefined8 *param_3,longlong param_4,
             byte param_5,char *param_6,ulonglong param_7)

{
  char cVar1;
  longlong *plVar2;
  ulonglong uVar3;
  LPVOID pvVar4;
  ulonglong uVar5;
  byte bVar6;
  uint uVar7;
  undefined8 *puVar8;
  _Facet_base *p_Var9;
  undefined8 *puVar10;
  LPVOID pvVar11;
  byte ****ppppbVar12;
  ulonglong uVar13;
  char *pcVar14;
  longlong lVar15;
  undefined1 auStackY_e8 [32];
  _Facet_base *local_a8;
  longlong *plStack_a0;
  undefined8 local_98 [2];
  undefined8 *local_88;
  byte ***local_80;
  undefined8 uStack_78;
  ulonglong local_70;
  ulonglong local_68;
  char local_60;
  undefined7 uStack_5f;
  undefined8 local_50;
  ulonglong uStack_48;
  ulonglong local_40;
  
  local_40 = DAT_140071348 ^ (ulonglong)auStackY_e8;
  if ((param_7 == 0) || ((*param_6 - 0x2bU & 0xfd) != 0)) {
    uVar13 = 0;
  }
  else {
    uVar13 = 1;
  }
  if (((((*(uint *)(param_4 + 0x18) & 0xe00) == 0x800) && (uVar13 + 2 <= param_7)) &&
      (param_6[uVar13] == '0')) && ((param_6[uVar13 + 1] + 0xa8U & 0xdf) == 0)) {
    uVar13 = uVar13 + 2;
  }
  plVar2 = *(longlong **)(*(longlong *)(param_4 + 0x40) + 8);
  plStack_a0 = plVar2;
  local_88 = param_2;
  (**(code **)(*plVar2 + 8))(plVar2);
  local_a8 = FUN_140009174((longlong)&local_a8);
  if (plVar2 != (longlong *)0x0) {
    puVar8 = (undefined8 *)(**(code **)(*plVar2 + 0x10))(plVar2);
    if (puVar8 != (undefined8 *)0x0) {
      (**(code **)*puVar8)(puVar8);
    }
  }
  local_80 = (byte ***)0x0;
  uStack_78 = 0;
  local_70 = 0;
  local_68 = 0;
  FUN_140008008((undefined1 (*) [32])&local_80,0,param_7);
  ppppbVar12 = &local_80;
  if (0xf < local_68) {
    ppppbVar12 = (byte ****)local_80;
  }
  (**(code **)(*(longlong *)local_a8 + 0x38))(local_a8,param_6,param_6 + param_7,ppppbVar12);
  plVar2 = *(longlong **)(*(longlong *)(param_4 + 0x40) + 8);
  plStack_a0 = plVar2;
  (**(code **)(*plVar2 + 8))(plVar2);
  p_Var9 = FUN_140013748((longlong)&local_a8);
  if (plVar2 != (longlong *)0x0) {
    puVar8 = (undefined8 *)(**(code **)(*plVar2 + 0x10))(plVar2);
    if (puVar8 != (undefined8 *)0x0) {
      (**(code **)*puVar8)(puVar8,1);
    }
  }
  (**(code **)(*(longlong *)p_Var9 + 0x28))(p_Var9,&local_60);
  pcVar14 = &local_60;
  if (0xf < uStack_48) {
    pcVar14 = (char *)CONCAT71(uStack_5f,local_60);
  }
  if ((byte)(*pcVar14 - 1U) < 0x7e) {
    bVar6 = (**(code **)(*(longlong *)p_Var9 + 0x20))(p_Var9);
    while (((cVar1 = *pcVar14, cVar1 != '\x7f' && ('\0' < cVar1)) &&
           ((ulonglong)(longlong)cVar1 < param_7 - uVar13))) {
      param_7 = param_7 - (longlong)cVar1;
      FUN_140015904((longlong *)&local_80,param_7,1,bVar6);
      if ('\0' < pcVar14[1]) {
        pcVar14 = pcVar14 + 1;
      }
    }
  }
  uVar5 = local_70;
  uVar3 = *(ulonglong *)(param_4 + 0x28);
  if (((longlong)uVar3 < 1) || (uVar3 <= local_70)) {
    lVar15 = 0;
  }
  else {
    lVar15 = uVar3 - local_70;
  }
  uVar7 = *(uint *)(param_4 + 0x18) & 0x1c0;
  local_a8 = (_Facet_base *)*param_3;
  plStack_a0 = (longlong *)param_3[1];
  if (uVar7 == 0x40) {
    ppppbVar12 = &local_80;
    if (0xf < local_68) {
      ppppbVar12 = (byte ****)local_80;
    }
    puVar8 = FUN_140014938(param_1,local_98,&local_a8,(byte *)ppppbVar12,uVar13);
  }
  else if (uVar7 == 0x100) {
    ppppbVar12 = &local_80;
    if (0xf < local_68) {
      ppppbVar12 = (byte ****)local_80;
    }
    puVar8 = FUN_140014938(param_1,local_98,&local_a8,(byte *)ppppbVar12,uVar13);
    local_a8 = (_Facet_base *)*puVar8;
    plStack_a0 = (longlong *)puVar8[1];
    puVar8 = FUN_1400149ec(param_1,local_98,&local_a8,param_5,lVar15);
    lVar15 = 0;
  }
  else {
    puVar8 = FUN_1400149ec(param_1,local_98,&local_a8,param_5,lVar15);
    lVar15 = 0;
    local_a8 = (_Facet_base *)*puVar8;
    plStack_a0 = (longlong *)puVar8[1];
    ppppbVar12 = &local_80;
    if (0xf < local_68) {
      ppppbVar12 = (byte ****)local_80;
    }
    puVar8 = FUN_140014938(param_1,local_98,&local_a8,(byte *)ppppbVar12,uVar13);
  }
  local_a8 = (_Facet_base *)*puVar8;
  plStack_a0 = (longlong *)puVar8[1];
  *param_3 = local_a8;
  param_3[1] = plStack_a0;
  ppppbVar12 = &local_80;
  if (0xf < local_68) {
    ppppbVar12 = (byte ****)local_80;
  }
  puVar10 = FUN_140014938(param_1,local_98,&local_a8,(byte *)((longlong)ppppbVar12 + uVar13),
                          uVar5 - uVar13);
  puVar8 = local_88;
  local_a8 = (_Facet_base *)*puVar10;
  plStack_a0 = (longlong *)puVar10[1];
  *(undefined8 *)(param_4 + 0x28) = 0;
  FUN_1400149ec(param_1,local_88,&local_a8,param_5,lVar15);
  if (0xf < uStack_48) {
    pvVar4 = (LPVOID)CONCAT71(uStack_5f,local_60);
    pvVar11 = pvVar4;
    if ((0xfff < uStack_48 + 1) &&
       (pvVar11 = *(LPVOID *)((longlong)pvVar4 + -8),
       0x1f < (ulonglong)((longlong)pvVar4 + (-8 - (longlong)pvVar11)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar11);
  }
  local_50 = _DAT_140056300;
  uStack_48 = _UNK_140056308;
  local_60 = '\0';
  if (0xf < local_68) {
    ppppbVar12 = (byte ****)local_80;
    if ((0xfff < local_68 + 1) &&
       (ppppbVar12 = (byte ****)local_80[-1],
       0x1f < (ulonglong)((longlong)local_80 + (-8 - (longlong)ppppbVar12)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppbVar12);
  }
  return puVar8;
}

