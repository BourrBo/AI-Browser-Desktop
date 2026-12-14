// FUN_14000a2cc @ 14000a2cc

void FUN_14000a2cc(undefined8 *param_1)

{
  undefined8 *puVar1;
  longlong lVar2;
  undefined8 uVar3;
  char cVar4;
  longlong *plVar5;
  undefined8 *puVar6;
  longlong local_18 [2];
  
  cVar4 = FUN_140009fb8((undefined8 *)*param_1,&PTR_DAT_140071098);
  if ((cVar4 == '\0') && (*(longlong *)(param_1[1] + 8) != 0)) {
    plVar5 = FUN_140008b44((longlong *)param_1[2],local_18,(undefined8 *)*param_1);
    puVar1 = (undefined8 *)param_1[1];
    lVar2 = *plVar5;
    puVar6 = (undefined8 *)(lVar2 + 0x28);
    if (puVar6 != puVar1) {
      uVar3 = *puVar6;
      *puVar6 = *puVar1;
      *puVar1 = uVar3;
      uVar3 = *(undefined8 *)(lVar2 + 0x30);
      *(undefined8 *)(lVar2 + 0x30) = puVar1[1];
      puVar1[1] = uVar3;
    }
    *(undefined **)*param_1 = PTR_DAT_140071098;
    plVar5 = (longlong *)param_1[1];
    lVar2 = *plVar5;
    FUN_1400020b8(plVar5,plVar5,*(longlong **)(lVar2 + 8));
    *(longlong *)(lVar2 + 8) = lVar2;
    *(longlong *)lVar2 = lVar2;
    *(longlong *)(lVar2 + 0x10) = lVar2;
    plVar5[1] = 0;
  }
  return;
}

