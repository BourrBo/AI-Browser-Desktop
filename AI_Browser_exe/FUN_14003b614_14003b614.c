// FUN_14003b614 @ 14003b614

void FUN_14003b614(undefined8 *param_1)

{
  undefined *puVar1;
  
  if (DAT_140073ae8 != '\0') {
    return;
  }
  LOCK();
  DAT_140073adc = 1;
  UNLOCK();
  if (*(int *)*param_1 == 0) {
    if (DAT_140073ae0 != DAT_140071348) {
      (*(code *)PTR__guard_dispatch_icall_1400553c8)(0,0,0);
    }
    puVar1 = &DAT_140073f60;
  }
  else {
    if (*(int *)*param_1 != 1) goto LAB_14003b68e;
    puVar1 = &DAT_140073f78;
  }
  FUN_14003d524(puVar1);
LAB_14003b68e:
  if (*(int *)*param_1 == 0) {
    FUN_14003d840((undefined8 *)&DAT_1400554b8,(undefined8 *)&DAT_1400554d8);
  }
  FUN_14003d840((undefined8 *)&DAT_1400554e0,(undefined8 *)&DAT_1400554e8);
  if (*(int *)param_1[1] == 0) {
    DAT_140073ae8 = '\x01';
    *(undefined1 *)param_1[2] = 1;
  }
  return;
}

