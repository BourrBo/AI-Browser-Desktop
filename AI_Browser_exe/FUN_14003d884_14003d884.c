// FUN_14003d884 @ 14003d884

undefined8 FUN_14003d884(undefined8 *param_1,undefined8 *param_2)

{
  undefined8 uVar1;
  
  while( true ) {
    if (param_1 == param_2) {
      return 0;
    }
    if ((*param_1 != 0) &&
       (uVar1 = (*(code *)PTR__guard_dispatch_icall_1400553c8)(), (int)uVar1 != 0)) break;
    param_1 = param_1 + 1;
  }
  return uVar1;
}

