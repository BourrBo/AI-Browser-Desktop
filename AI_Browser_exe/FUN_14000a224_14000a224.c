// FUN_14000a224 @ 14000a224

void FUN_14000a224(undefined8 *param_1,undefined8 *param_2,undefined8 *param_3)

{
  longlong lVar1;
  undefined8 *puVar2;
  char cVar3;
  undefined **ppuVar4;
  longlong *plVar5;
  undefined8 *puVar6;
  longlong local_18 [2];
  
  cVar3 = FUN_140009fb8((undefined8 *)*param_1,&PTR_DAT_140071098);
  if (cVar3 == '\0') {
    ppuVar4 = FUN_140010b44(param_2);
    if (ppuVar4 != (undefined **)0x0) {
      plVar5 = FUN_140008a40((longlong *)param_1[1],local_18,ppuVar4);
      lVar1 = *plVar5;
      puVar2 = *(undefined8 **)(lVar1 + 0x30);
      if (puVar2 == *(undefined8 **)(lVar1 + 0x38)) {
        FUN_140001f24((longlong *)(lVar1 + 0x28),puVar2,param_3);
      }
      else {
        *puVar2 = 0;
        puVar2[1] = 0;
        puVar2[2] = 0;
        puVar2[3] = 0;
        puVar6 = param_3;
        if (7 < (ulonglong)param_3[3]) {
          puVar6 = (undefined8 *)*param_3;
        }
        FUN_140001b00(puVar2,puVar6,param_3[2]);
        *(longlong *)(lVar1 + 0x30) = *(longlong *)(lVar1 + 0x30) + 0x20;
      }
    }
  }
  return;
}

