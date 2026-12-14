// FUN_14001f664 @ 14001f664

undefined8 * FUN_14001f664(undefined8 *param_1,undefined8 *param_2,undefined1 (*param_3) [32])

{
  longlong lVar1;
  ulonglong uVar2;
  undefined7 uVar3;
  undefined8 *puVar4;
  undefined1 local_res10;
  
  uVar3 = (undefined7)((ulonglong)param_2 >> 8);
  lVar1 = param_2[2];
  uVar2 = FUN_14002d22c(param_3);
  if (uVar2 <= 0x7ffffffffffffffeU - lVar1) {
    puVar4 = param_2;
    if (7 < (ulonglong)param_2[3]) {
      puVar4 = (undefined8 *)*param_2;
    }
    FUN_140017318(param_1,CONCAT71(uVar3,local_res10),param_2,puVar4,lVar1,(undefined8 *)param_3,
                  uVar2);
    return param_1;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140004dbc();
}

