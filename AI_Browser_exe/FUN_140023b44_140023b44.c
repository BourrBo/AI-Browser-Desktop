// FUN_140023b44 @ 140023b44

undefined8 * FUN_140023b44(undefined8 *param_1)

{
  undefined8 *puVar1;
  size_t sVar2;
  undefined8 *puVar3;
  
  puVar1 = DAT_140072d68;
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  if (puVar1 == (undefined8 *)0x0) {
    sVar2 = strlen("");
    FUN_140001854(param_1,(undefined8 *)&DAT_14005557d,sVar2);
  }
  else {
    puVar3 = puVar1;
    if (0xf < (ulonglong)puVar1[3]) {
      puVar3 = (undefined8 *)*puVar1;
    }
    FUN_140001a3c(param_1,puVar3,puVar1[2]);
  }
  return param_1;
}

