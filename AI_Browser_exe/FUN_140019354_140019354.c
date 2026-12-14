// FUN_140019354 @ 140019354

undefined8 * FUN_140019354(undefined8 *param_1,undefined1 (*param_2) [32],undefined8 *param_3)

{
  longlong lVar1;
  ulonglong uVar2;
  undefined8 *puVar3;
  undefined1 local_res18;
  
  uVar2 = FUN_14002d22c(param_2);
  lVar1 = param_3[2];
  if (uVar2 <= 0x7ffffffffffffffeU - lVar1) {
    puVar3 = param_3;
    if (7 < (ulonglong)param_3[3]) {
      puVar3 = (undefined8 *)*param_3;
    }
    FUN_140017318(param_1,CONCAT71((int7)((ulonglong)lVar1 >> 8),local_res18),param_3,
                  (undefined8 *)param_2,uVar2,puVar3,lVar1);
    return param_1;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140004dbc();
}

