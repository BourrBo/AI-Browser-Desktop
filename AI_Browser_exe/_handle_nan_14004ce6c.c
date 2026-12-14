// _handle_nan @ 14004ce6c

/* Library Function - Single Match
    _handle_nan
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

ulonglong _handle_nan(ulonglong param_1)

{
  return param_1 | 0x8000000000000;
}

