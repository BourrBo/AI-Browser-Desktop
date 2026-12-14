// FUN_1400226e8 @ 1400226e8

undefined8 * FUN_1400226e8(undefined8 *param_1,char *param_2,undefined8 *param_3)

{
  ulonglong uVar1;
  size_t sVar2;
  undefined8 *puVar3;
  undefined1 local_res18;
  
  sVar2 = strlen(param_2);
  uVar1 = param_3[2];
  if (sVar2 <= 0x7fffffffffffffff - uVar1) {
    puVar3 = param_3;
    if (0xf < (ulonglong)param_3[3]) {
      puVar3 = (undefined8 *)*param_3;
    }
    FUN_1400229f4(param_1,CONCAT71((int7)(uVar1 >> 8),local_res18),param_3,(undefined8 *)param_2,
                  sVar2,puVar3,uVar1);
    return param_1;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140004dbc();
}

